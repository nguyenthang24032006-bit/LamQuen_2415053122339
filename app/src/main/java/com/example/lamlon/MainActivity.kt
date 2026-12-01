package com.example.lamlon

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.lamlon.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var luotCuoi_2339: LuotNhan? = null
    private var demMa_2339: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.txtSinhVien.text = "Nguyen Dang Thang - 2415053122339 - TRY20"

        binding.btnKiemTra.setOnClickListener {
            kiemTra_2339()
        }

        binding.btnXoa.setOnClickListener {
            xoa_2339()
        }
    }

    fun kiemTra_2339() {
        binding.edtTen.error = null
        binding.edtSoLuong.error = null

        val tenChuan = binding.edtTen.text.toString().chuanHoaTen_2339()
        val slStr = binding.edtSoLuong.text.toString().trim()
        val soLuong = slStr.toIntOrNull()

        var hopLe = true

        if (tenChuan.length !in 2..40) {
            binding.edtTen.error = "Tên phải từ 2 đến 40 ký tự"
            hopLe = false
        }

        if (soLuong == null || soLuong !in 1..9) {
            binding.edtSoLuong.error = "Số lượng phải là số nguyên từ 1 đến 9"
            hopLe = false
        }

        if (!hopLe) {
            luotCuoi_2339 = null
            binding.txtKetQua.text = ""
            binding.txtMaLuot.text = ""
            return
        }

        demMa_2339++
        val maMoi = QuyTacPhieu_2339.taoMaPhieu_2339(demMa_2339)
        luotCuoi_2339 = LuotNhan(
            maLuot_2339 = maMoi,
            hoTen_2339 = tenChuan,
            soLuong_2339 = soLuong!!
        )

        luotCuoi_2339?.let { item ->
            binding.txtKetQua.text = "Xin chào ${item.hoTen_2339}, số lượng: ${item.soLuong_2339}"
            binding.txtMaLuot.text = item.maLuot_2339
        }
    }

    fun xoa_2339() {
        binding.edtTen.text.clear()
        binding.edtSoLuong.text.clear()
        binding.edtTen.error = null
        binding.edtSoLuong.error = null
        binding.txtKetQua.text = ""
        binding.txtMaLuot.text = ""
        luotCuoi_2339 = null
    }
}