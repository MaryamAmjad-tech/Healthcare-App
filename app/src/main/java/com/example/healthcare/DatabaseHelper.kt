package com.example.healthcare

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.util.Log
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "Healthcare.db"
        private const val DATABASE_VERSION = 24 // Incremented database version to apply schema change
    }

    override fun onCreate(db: SQLiteDatabase) {
        // Create Tables
        db.execSQL("CREATE TABLE users (id INTEGER PRIMARY KEY AUTOINCREMENT, username TEXT UNIQUE, email TEXT, password TEXT, role TEXT)")
        db.execSQL("CREATE TABLE doctors (id INTEGER PRIMARY KEY AUTOINCREMENT, username TEXT, name TEXT, speciality TEXT, hospital TEXT, experience TEXT, phone TEXT, fees TEXT, availability TEXT)")
        db.execSQL("CREATE TABLE appointments (id INTEGER PRIMARY KEY AUTOINCREMENT, doctorName TEXT, patientName TEXT, date TEXT, time TEXT, status TEXT)")
        db.execSQL("CREATE TABLE duty_doctors (id INTEGER PRIMARY KEY AUTOINCREMENT, doctorId INTEGER, date TEXT, shift TEXT, status TEXT)")
        db.execSQL("CREATE TABLE lab_tests (id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, description TEXT, price REAL)")
        db.execSQL("CREATE TABLE medicines (id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, description TEXT, price REAL)")
        db.execSQL("CREATE TABLE orders (id INTEGER PRIMARY KEY AUTOINCREMENT, username TEXT, medicineName TEXT, quantity INTEGER, price REAL)")
        db.execSQL("CREATE TABLE lab_test_orders (id INTEGER PRIMARY KEY AUTOINCREMENT, username TEXT, labTestName TEXT, date TEXT, time TEXT, homeSample INTEGER, price REAL)")
        db.execSQL("CREATE TABLE health_articles (id INTEGER PRIMARY KEY AUTOINCREMENT, title TEXT, content TEXT, imageResId INTEGER)") // Added imageResId

        // Add Default Data
        addDefaultAdmin(db)
        addDefaultLabTests(db)
        addDefaultMedicines(db)
        addDefaultHealthArticles(db)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS users")
        db.execSQL("DROP TABLE IF EXISTS doctors")
        db.execSQL("DROP TABLE IF EXISTS appointments")
        db.execSQL("DROP TABLE IF EXISTS duty_doctors")
        db.execSQL("DROP TABLE IF EXISTS lab_tests")
        db.execSQL("DROP TABLE IF EXISTS medicines")
        db.execSQL("DROP TABLE IF EXISTS orders")
        db.execSQL("DROP TABLE IF EXISTS lab_test_orders")
        db.execSQL("DROP TABLE IF EXISTS health_articles")
        onCreate(db)
    }

    // --- Default Data Population ---
    private fun addDefaultAdmin(db: SQLiteDatabase) {
        val cursor = db.rawQuery("SELECT * FROM users WHERE username = ?", arrayOf("admin"))
        if (cursor.count == 0) {
            val values = ContentValues().apply { put("username", "admin"); put("email", "admin@healthcare.com"); put("password", "admin"); put("role", "admin") }
            db.insert("users", null, values)
        }
        cursor.close()
    }

    private fun addDefaultLabTests(db: SQLiteDatabase) {
        addLabTestInternal(db, "Full Body Checkup", "", 999.0)
        addLabTestInternal(db, "Blood Glucose Fasting", "", 299.0)
        addLabTestInternal(db, "COVID-19 Antibody", "", 499.0)
        addLabTestInternal(db, "Thyroid Check", "", 899.0)
        addLabTestInternal(db, "Immunity Check", "", 699.0)
    }

    private fun addDefaultMedicines(db: SQLiteDatabase) {
        addMedicine(db, "Paracetamol", "Fever and pain relief", 10.0)
        addMedicine(db, "Ibuprofen", "Pain and inflammation relief", 15.0)
        addMedicine(db, "Aspirin", "Pain reliever", 5.0)
        addMedicine(db, "Antacid", "Neutralizes stomach acidity", 8.0)
        addMedicine(db, "Cough Syrup", "Soothes cough", 20.0)
    }

    private fun addDefaultHealthArticles(db: SQLiteDatabase) {
        addHealthArticle(db, "Walking Daily", "Regular walking has many health benefits.", R.drawable.health1)
        addHealthArticle(db, "Home care of COVID-19", "If you have mild COVID-19 symptoms, you can recover at home.", R.drawable.health2)
        addHealthArticle(db, "Stop Smoking", "Quitting smoking is one of the best things you can do for your health.", R.drawable.health3)
        addHealthArticle(db, "Body Cramps", "Body cramps can be caused by dehydration, electrolyte imbalances, and muscle fatigue.", R.drawable.health4)
        addHealthArticle(db, "Healthy Gut", "A healthy gut is essential for overall health.", R.drawable.health5)
    }

    // --- Public Helper Methods ---
    fun addUser(username: String, email: String, password: String, role: String): Long {
        val values = ContentValues().apply { put("username", username); put("email", email); put("password", password); put("role", role) }
        return writableDatabase.insert("users", null, values)
    }

    fun getAllUsers(): List<User> {
        val userList = ArrayList<User>()
        val cursor = readableDatabase.rawQuery("SELECT * FROM users", null)
        if (cursor.moveToFirst()) {
            do {
                userList.add(User(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                    username = cursor.getString(cursor.getColumnIndexOrThrow("username")),
                    email = cursor.getString(cursor.getColumnIndexOrThrow("email")),
                    password = cursor.getString(cursor.getColumnIndexOrThrow("password")),
                    role = cursor.getString(cursor.getColumnIndexOrThrow("role"))
                ))
            } while (cursor.moveToNext())
        }
        cursor.close()
        return userList
    }

    fun getUser(username: String): User? {
        val cursor = readableDatabase.rawQuery("SELECT * FROM users WHERE username = ?", arrayOf(username))
        var user: User? = null
        if (cursor.moveToFirst()) {
            user = User(
                id = cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                username = cursor.getString(cursor.getColumnIndexOrThrow("username")),
                email = cursor.getString(cursor.getColumnIndexOrThrow("email")),
                password = cursor.getString(cursor.getColumnIndexOrThrow("password")),
                role = cursor.getString(cursor.getColumnIndexOrThrow("role"))
            )
        }
        cursor.close()
        return user
    }

    fun updateUser(id: Int, email: String, password: String) {
        val values = ContentValues().apply { put("email", email); put("password", password) }
        writableDatabase.update("users", values, "id = ?", arrayOf(id.toString()))
    }

    fun addDoctor(username: String, name: String, speciality: String, hospital: String, experience: String, phone: String, fees: String, availability: String) {
        val values = ContentValues().apply { put("username", username); put("name", name); put("speciality", speciality); put("hospital", hospital); put("experience", experience); put("phone", phone); put("fees", fees); put("availability", availability) }
        writableDatabase.insert("doctors", null, values)
    }
    
    fun getAllDoctors(): List<Doctor> {
        val doctorList = ArrayList<Doctor>()
        val cursor = readableDatabase.rawQuery("SELECT * FROM doctors", null)
        if (cursor.moveToFirst()) {
            do {
                doctorList.add(Doctor(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                    username = cursor.getString(cursor.getColumnIndexOrThrow("username")),
                    name = cursor.getString(cursor.getColumnIndexOrThrow("name")),
                    speciality = cursor.getString(cursor.getColumnIndexOrThrow("speciality")),
                    hospital = cursor.getString(cursor.getColumnIndexOrThrow("hospital")),
                    experience = cursor.getString(cursor.getColumnIndexOrThrow("experience")),
                    phone = cursor.getString(cursor.getColumnIndexOrThrow("phone")),
                    fees = cursor.getString(cursor.getColumnIndexOrThrow("fees")),
                    availability = cursor.getString(cursor.getColumnIndexOrThrow("availability"))
                ))
            } while (cursor.moveToNext())
        }
        cursor.close()
        return doctorList
    }

    fun getDoctorsBySpeciality(speciality: String): List<Doctor> {
        val doctorList = ArrayList<Doctor>()
        val cursor = readableDatabase.rawQuery("SELECT * FROM doctors WHERE speciality = ?", arrayOf(speciality))
        if (cursor.moveToFirst()) {
            do {
                doctorList.add(Doctor(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                    username = cursor.getString(cursor.getColumnIndexOrThrow("username")),
                    name = cursor.getString(cursor.getColumnIndexOrThrow("name")),
                    speciality = cursor.getString(cursor.getColumnIndexOrThrow("speciality")),
                    hospital = cursor.getString(cursor.getColumnIndexOrThrow("hospital")),
                    experience = cursor.getString(cursor.getColumnIndexOrThrow("experience")),
                    phone = cursor.getString(cursor.getColumnIndexOrThrow("phone")),
                    fees = cursor.getString(cursor.getColumnIndexOrThrow("fees")),
                    availability = cursor.getString(cursor.getColumnIndexOrThrow("availability"))
                ))
            } while (cursor.moveToNext())
        }
        cursor.close()
        return doctorList
    }

    fun getDoctorByUsername(username: String): Doctor? {
        val cursor = readableDatabase.rawQuery("SELECT * FROM doctors WHERE username = ?", arrayOf(username))
        var doctor: Doctor? = null
        if (cursor.moveToFirst()) {
            doctor = Doctor(
                id = cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                username = cursor.getString(cursor.getColumnIndexOrThrow("username")),
                name = cursor.getString(cursor.getColumnIndexOrThrow("name")),
                speciality = cursor.getString(cursor.getColumnIndexOrThrow("speciality")),
                hospital = cursor.getString(cursor.getColumnIndexOrThrow("hospital")),
                experience = cursor.getString(cursor.getColumnIndexOrThrow("experience")),
                phone = cursor.getString(cursor.getColumnIndexOrThrow("phone")),
                fees = cursor.getString(cursor.getColumnIndexOrThrow("fees")),
                availability = cursor.getString(cursor.getColumnIndexOrThrow("availability"))
            )
        }
        cursor.close()
        return doctor
    }

    fun getDoctorByName(name: String): Doctor? {
        val cursor = readableDatabase.rawQuery("SELECT * FROM doctors WHERE name = ?", arrayOf(name))
        var doctor: Doctor? = null
        if (cursor.moveToFirst()) {
            doctor = Doctor(
                id = cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                username = cursor.getString(cursor.getColumnIndexOrThrow("username")),
                name = cursor.getString(cursor.getColumnIndexOrThrow("name")),
                speciality = cursor.getString(cursor.getColumnIndexOrThrow("speciality")),
                hospital = cursor.getString(cursor.getColumnIndexOrThrow("hospital")),
                experience = cursor.getString(cursor.getColumnIndexOrThrow("experience")),
                phone = cursor.getString(cursor.getColumnIndexOrThrow("phone")),
                fees = cursor.getString(cursor.getColumnIndexOrThrow("fees")),
                availability = cursor.getString(cursor.getColumnIndexOrThrow("availability"))
            )
        }
        cursor.close()
        return doctor
    }

    fun isDoctorAvailable(doctorName: String, date: String, time: String): Boolean {
        val doctor = getDoctorByName(doctorName)
        if (doctor != null) {
            val dutyCursor = readableDatabase.rawQuery("SELECT * FROM duty_doctors WHERE doctorId = ? AND date = ? AND status != 'On Leave'", arrayOf(doctor.id.toString(), date))
            val isAvailable = dutyCursor.count > 0
            dutyCursor.close()
            return isAvailable
        } else {
            return false
        }
    }

    fun addAppointment(doctorName: String, patientName: String, date: String, time: String) {
        val values = ContentValues().apply { put("doctorName", doctorName); put("patientName", patientName); put("date", date); put("time", time); put("status", "Pending") }
        writableDatabase.insert("appointments", null, values)
    }

    fun getAppointmentsForDoctor(doctorUsername: String): List<Appointment> {
        val doctor = getDoctorByUsername(doctorUsername)
        val appointmentList = ArrayList<Appointment>()
        if (doctor != null) {
            val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
            val cursor = readableDatabase.rawQuery("SELECT * FROM appointments WHERE doctorName = ?", arrayOf(doctor.name))
            if (cursor.moveToFirst()) {
                do {
                    try {
                        val id = cursor.getInt(cursor.getColumnIndexOrThrow("id"))
                        val patientName = cursor.getString(cursor.getColumnIndexOrThrow("patientName"))
                        val dateStr = cursor.getString(cursor.getColumnIndexOrThrow("date"))
                        val time = cursor.getString(cursor.getColumnIndexOrThrow("time"))
                        val status = cursor.getString(cursor.getColumnIndexOrThrow("status"))

                        val date = if (dateStr != null) dateFormat.parse(dateStr) else Date()

                        appointmentList.add(Appointment(
                            id = id,
                            doctorName = doctor.name,
                            patientName = patientName ?: "",
                            date = date ?: Date(),
                            time = time ?: "",
                            status = status ?: ""
                        ))
                    } catch (e: ParseException) {
                        Log.e("DatabaseHelper", "Error parsing date for appointment", e)
                    } catch (e: Exception) {
                        Log.e("DatabaseHelper", "Error loading appointment", e)
                    }
                } while (cursor.moveToNext())
            }
            cursor.close()
        }
        return appointmentList
    }

    fun getAppointmentsForPatient(patientName: String): List<Appointment> {
        val appointmentList = ArrayList<Appointment>()
        val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        val cursor = readableDatabase.rawQuery("SELECT * FROM appointments WHERE patientName = ?", arrayOf(patientName))
        if (cursor.moveToFirst()) {
            do {
                try {
                    val id = cursor.getInt(cursor.getColumnIndexOrThrow("id"))
                    val doctorName = cursor.getString(cursor.getColumnIndexOrThrow("doctorName"))
                    val dateStr = cursor.getString(cursor.getColumnIndexOrThrow("date"))
                    val time = cursor.getString(cursor.getColumnIndexOrThrow("time"))
                    val status = cursor.getString(cursor.getColumnIndexOrThrow("status"))

                    val date = if (dateStr != null) dateFormat.parse(dateStr) else Date()

                    appointmentList.add(Appointment(
                        id = id,
                        doctorName = doctorName ?: "",
                        patientName = patientName,
                        date = date ?: Date(),
                        time = time ?: "",
                        status = status ?: ""
                    ))
                } catch (e: ParseException) {
                    Log.e("DatabaseHelper", "Error parsing date for appointment", e)
                } catch (e: Exception) {
                    Log.e("DatabaseHelper", "Error loading appointment", e)
                }
            } while (cursor.moveToNext())
        }
        cursor.close()
        return appointmentList
    }

    fun updateAppointmentStatus(appointmentId: Int, status: String): Int {
        val values = ContentValues().apply { put("status", status) }
        return writableDatabase.update("appointments", values, "id = ?", arrayOf(appointmentId.toString()))
    }

    fun addDuty(doctorUsername: String, date: Date, shift: String, status: String) {
        val doctor = getDoctorByUsername(doctorUsername)
        if (doctor != null) {
            val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            val values = ContentValues().apply { put("doctorId", doctor.id); put("date", dateFormat.format(date)); put("shift", shift); put("status", status) }
            writableDatabase.insert("duty_doctors", null, values)
        }
    }

    fun getDutiesForDoctor(doctorUsername: String): List<Duty> {
        val doctor = getDoctorByUsername(doctorUsername)
        val dutyList = ArrayList<Duty>()
        if (doctor != null) {
            val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            val cursor = readableDatabase.rawQuery("SELECT * FROM duty_doctors WHERE doctorId = ?", arrayOf(doctor.id.toString()))
            if (cursor.moveToFirst()) {
                do {
                    try {
                        val id = cursor.getInt(cursor.getColumnIndexOrThrow("id"))
                        val dateStr = cursor.getString(cursor.getColumnIndexOrThrow("date"))
                        val shift = cursor.getString(cursor.getColumnIndexOrThrow("shift"))
                        val status = cursor.getString(cursor.getColumnIndexOrThrow("status"))

                        val date = if (dateStr != null) dateFormat.parse(dateStr) else Date()

                        dutyList.add(Duty(
                            id = id,
                            doctorId = doctor.id,
                            date = date ?: Date(),
                            shift = shift ?: "",
                            status = status ?: ""
                        ))
                    } catch (e: ParseException) {
                        Log.e("DatabaseHelper", "Error parsing date for duty", e)
                    } catch (e: Exception) {
                        Log.e("DatabaseHelper", "Error loading duty", e)
                    }
                } while (cursor.moveToNext())
            }
            cursor.close()
        }
        return dutyList
    }

    fun updateDuty(dutyId: Int, date: Date, shift: String, status: String) {
        val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        val values = ContentValues().apply { put("date", dateFormat.format(date)); put("shift", shift); put("status", status) }
        writableDatabase.update("duty_doctors", values, "id = ?", arrayOf(dutyId.toString()))
    }

    fun deleteDuty(dutyId: Int) {
        writableDatabase.delete("duty_doctors", "id = ?", arrayOf(dutyId.toString()))
    }

    private fun addLabTestInternal(db: SQLiteDatabase, name: String, description: String, price: Double) {
        val values = ContentValues().apply { put("name", name); put("description", description); put("price", price) }
        db.insert("lab_tests", null, values)
    }

    fun addLabTest(name: String, description: String, price: Double) {
        val values = ContentValues().apply { put("name", name); put("description", description); put("price", price) }
        writableDatabase.insert("lab_tests", null, values)
    }

    fun updateLabTest(id: Int, name: String, description: String, price: Double) {
        val values = ContentValues().apply { put("name", name); put("description", description); put("price", price) }
        writableDatabase.update("lab_tests", values, "id = ?", arrayOf(id.toString()))
    }

    fun deleteLabTest(id: Int) {
        writableDatabase.delete("lab_tests", "id = ?", arrayOf(id.toString()))
    }

    fun getAllLabTests(): List<LabTest> {
        val labTestList = ArrayList<LabTest>()
        val cursor = readableDatabase.rawQuery("SELECT * FROM lab_tests", null)
        if (cursor.moveToFirst()) {
            do {
                labTestList.add(LabTest(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                    name = cursor.getString(cursor.getColumnIndexOrThrow("name")),
                    description = cursor.getString(cursor.getColumnIndexOrThrow("description")),
                    price = cursor.getDouble(cursor.getColumnIndexOrThrow("price"))
                ))
            } while (cursor.moveToNext())
        }
        cursor.close()
        return labTestList
    }

    fun addOrder(username: String, medicineName: String, quantity: Int, price: Double) {
        val values = ContentValues().apply { put("username", username); put("medicineName", medicineName); put("quantity", quantity); put("price", price) }
        writableDatabase.insert("orders", null, values)
    }

    fun addLabTestOrder(username: String, labTestName: String, date: String, time: String, homeSample: Boolean, price: Double) {
        val values = ContentValues().apply { put("username", username); put("labTestName", labTestName); put("date", date); put("time", time); put("homeSample", if (homeSample) 1 else 0); put("price", price) }
        writableDatabase.insert("lab_test_orders", null, values)
    }

    fun getLabTestOrdersForUser(username: String): List<LabTestOrder> {
        val orderList = ArrayList<LabTestOrder>()
        val cursor = readableDatabase.rawQuery("SELECT * FROM lab_test_orders WHERE username = ?", arrayOf(username))
        if (cursor.moveToFirst()) {
            do {
                orderList.add(LabTestOrder(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                    username = username,
                    labTestName = cursor.getString(cursor.getColumnIndexOrThrow("labTestName")),
                    date = cursor.getString(cursor.getColumnIndexOrThrow("date")),
                    time = cursor.getString(cursor.getColumnIndexOrThrow("time")),
                    homeSample = cursor.getInt(cursor.getColumnIndexOrThrow("homeSample")) == 1,
                    price = cursor.getDouble(cursor.getColumnIndexOrThrow("price"))
                ))
            } while (cursor.moveToNext())
        }
        cursor.close()
        return orderList
    }

    fun getOrdersForUser(username: String): List<Order> {
        val orderList = ArrayList<Order>()
        val cursor = readableDatabase.rawQuery("SELECT * FROM orders WHERE username = ?", arrayOf(username))
        if (cursor.moveToFirst()) {
            do {
                orderList.add(Order(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                    username = username,
                    medicineName = cursor.getString(cursor.getColumnIndexOrThrow("medicineName")),
                    quantity = cursor.getInt(cursor.getColumnIndexOrThrow("quantity")),
                    price = cursor.getDouble(cursor.getColumnIndexOrThrow("price"))
                ))
            } while (cursor.moveToNext())
        }
        cursor.close()
        return orderList
    }

    fun deleteOrder(orderId: Int) {
        writableDatabase.delete("orders", "id = ?", arrayOf(orderId.toString()))
    }

    fun deleteLabTestOrder(orderId: Int) {
        writableDatabase.delete("lab_test_orders", "id = ?", arrayOf(orderId.toString()))
    }

    fun clearCart(username: String) {
        writableDatabase.delete("orders", "username = ?", arrayOf(username))
        writableDatabase.delete("lab_test_orders", "username = ?", arrayOf(username))
    }

    private fun addHealthArticle(db: SQLiteDatabase, title: String, content: String, imageResId: Int) {
        val values = ContentValues().apply { put("title", title); put("content", content); put("imageResId", imageResId) }
        db.insert("health_articles", null, values)
    }

    fun getAllHealthArticles(): List<HealthArticle> {
        val articleList = ArrayList<HealthArticle>()
        val cursor = readableDatabase.rawQuery("SELECT * FROM health_articles", null)
        if (cursor.moveToFirst()) {
            do {
                articleList.add(HealthArticle(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                    title = cursor.getString(cursor.getColumnIndexOrThrow("title")),
                    content = cursor.getString(cursor.getColumnIndexOrThrow("content")),
                    imageResId = cursor.getInt(cursor.getColumnIndexOrThrow("imageResId"))
                ))
            } while (cursor.moveToNext())
        }
        cursor.close()
        return articleList
    }

    private fun addMedicine(db: SQLiteDatabase, name: String, description: String, price: Double) {
        val values = ContentValues().apply { put("name", name); put("description", description); put("price", price) }
        db.insert("medicines", null, values)
    }

    fun getAllMedicines(): List<Medicine> {
        val medicineList = ArrayList<Medicine>()
        val cursor = readableDatabase.rawQuery("SELECT * FROM medicines", null)
        if (cursor.moveToFirst()) {
            do {
                medicineList.add(Medicine(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                    name = cursor.getString(cursor.getColumnIndexOrThrow("name")),
                    description = cursor.getString(cursor.getColumnIndexOrThrow("description")),
                    price = cursor.getDouble(cursor.getColumnIndexOrThrow("price"))
                ))
            } while (cursor.moveToNext())
        }
        cursor.close()
        return medicineList
    }
}
