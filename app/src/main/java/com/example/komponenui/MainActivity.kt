package com.example.komponenui

import android.os.Bundle
import android.widget.*
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {

    data class Mahasiswa(
        val nama: String,
        val nim: String,
        val prodi: String,
        val semester: String,
        val jenisKelamin: String,
        val hobi: String,
        val alamat: String
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val edtNama = findViewById<EditText>(R.id.edtNama)
        val edtNim = findViewById<EditText>(R.id.edtNim)
        val spProdi = findViewById<Spinner>(R.id.spProdi)
        val spSemester = findViewById<Spinner>(R.id.spSemester)
        val rgJenisKelamin = findViewById<RadioGroup>(R.id.rgJenisKelamin)

        val cbMembaca = findViewById<CheckBox>(R.id.cbMembaca)
        val cbOlahraga = findViewById<CheckBox>(R.id.cbOlahraga)
        val cbGaming = findViewById<CheckBox>(R.id.cbGaming)

        val edtAlamat = findViewById<EditText>(R.id.edtAlamat)
        val btnSimpan = findViewById<Button>(R.id.btnSimpan)
        val btnReset = findViewById<Button>(R.id.btnReset)
        val txtHasil = findViewById<TextView>(R.id.txtHasil)

        val daftarProdi = arrayOf(
            "Pilih Program Studi",
            "Teknik Informatika",
            "Sistem Informasi",
            "Teknik Komputer",
            "Ilmu Komputer"
        )

        val adapterProdi = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            daftarProdi
        )
        adapterProdi.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spProdi.adapter = adapterProdi

        val daftarSemester = arrayOf(
            "Pilih Semester",
            "1", "2", "3", "4", "5", "6", "7", "8"
        )

        val adapterSemester = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            daftarSemester
        )
        adapterSemester.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spSemester.adapter = adapterSemester

        btnSimpan.setOnClickListener {

            val nama = edtNama.text.toString().trim()
            val nim = edtNim.text.toString().trim()
            val prodi = spProdi.selectedItem.toString()
            val semester = spSemester.selectedItem.toString()
            val alamat = edtAlamat.text.toString().trim()

            val jenisKelamin = when (rgJenisKelamin.checkedRadioButtonId) {
                R.id.rbLaki -> "Laki-laki"
                R.id.rbPerempuan -> "Perempuan"
                else -> ""
            }

            val listHobi = mutableListOf<String>()
            if (cbMembaca.isChecked) listHobi.add("Membaca")
            if (cbOlahraga.isChecked) listHobi.add("Olahraga")
            if (cbGaming.isChecked) listHobi.add("Gaming")

            val hobi = listHobi.joinToString(", ")

            if (
                nama.isEmpty() ||
                nim.isEmpty() ||
                prodi == "Pilih Program Studi" ||
                semester == "Pilih Semester" ||
                jenisKelamin.isEmpty() ||
                alamat.isEmpty()
            ) {
                txtHasil.text = "Semua data harus diisi dengan lengkap."
                return@setOnClickListener
            }

            if (nim.length < 8) {
                txtHasil.text = "NIM minimal 8 digit!"
                return@setOnClickListener
            }

            val mahasiswa = Mahasiswa(
                nama,
                nim,
                prodi,
                semester,
                jenisKelamin,
                hobi,
                alamat
            )

            txtHasil.text = tampilkanDataMahasiswa(mahasiswa)
        }

        btnReset.setOnClickListener {
            edtNama.text.clear()
            edtNim.text.clear()
            edtAlamat.text.clear()

            spProdi.setSelection(0)
            spSemester.setSelection(0)

            rgJenisKelamin.clearCheck()

            cbMembaca.isChecked = false
            cbOlahraga.isChecked = false
            cbGaming.isChecked = false

            txtHasil.text = "Hasil input akan tampil di sini"
        }
    }

    private fun tampilkanDataMahasiswa(m: Mahasiswa): String {
        return """
            FORM REGISTRASI MAHASISWA BARU
            -------------------------------
            Nama           : ${m.nama}
            NIM            : ${m.nim}
            Program Studi  : ${m.prodi}
            Semester       : ${m.semester}
            Jenis Kelamin  : ${m.jenisKelamin}
            Hobi           : ${m.hobi}
            Alamat         : ${m.alamat}
        """.trimIndent()
    }
}