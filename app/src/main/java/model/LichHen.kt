package com.example.bacsi_23115141122110.model

import java.io.Serializable

data class LichHen(
    val maBacSi: String,
    val hoTenBenhNhan: String,
    val sdt: String,
    val tuoi: Int,
    val ngayKham: String,
    val gioKham: String,
    val trangThai: String = "Chờ khám"
) : Serializable


