/* 
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
$(document).ready(function () {

    // AJAX to get data from the controller
    $.ajax({
        url: "/nilai/SiswaCtr",
        method: "GET",
        dataType: "json",
        success: function (data) {
            $("#tabelsiswa").dataTable({
                serverside: true,
                processing: true,
                data: data,
                sort: true,
                searching: true,
                paging: true,
                columns: [
                    { 'data': 'nis', 'name': 'nis', 'type': 'string' },
                    { 'data': 'nama' },
                    { 'data': 'jenkel' },
                    { 'data': 'telepon' },
                    { 'data': 'alamat' },
                    {
                        'data': null,
                        'className': 'dt-right',
                        'mRender': function (o) {
                            return "<a class='btn btn-outline-success btn-sm' id='btnEdit'>EDIT</a>" +
                                "&nbsp;&nbsp;" +
                                "<a class='btn btn-outline-danger btn-sm' id='btnDel'>HAPUS</a>";
                        }
                    }
                ]
            });
        }
    });

    // Variabel global menyimpan value yang akan dikirim ke controller
    var nis, nama, jenkel, telepon, alamat, page;

    // Procedure menyimpan value dari HTML ke variabel global
    function getInputValue() {
        nis = $("#nis").val();
        nama = $("#nama").val();
        jenkel = $("#jenkel").children("option:selected").val();
        telepon = $("#telepon").val();
        alamat = $("#alamat").val();
    }

    // Procedure Tambah Data
    $('#btnAdd').click(function () {
        $("#myModal").show();
        $("#titel1").show();
        $("#titel2").hide();
        $("#nis").prop('disabled', false);
        page="tambah";
    });

    // MENTIMPAN DATA
    $("#btnSave").on("click", function () {
        getInputValue();

        // Validasi jika kosong
        if (nis === "") {
            alert("NIS harus diisi").focus();
        } else if (nama === "") {
            alert("Nama siswa harus diisi").focus();
        } else {
            // Langsung kirim value ke controller
            $.post("/nilai/SiswaCtr", {
                page: page,
                nis: nis,
                nama: nama,
                jenkel: jenkel,
                telepon: telepon,
                alamat: alamat
            }, function (data, status) {
                // Jika pengiriman data sukses, tampilkan respon yang dikirim kontroller
                alert(data);
                location.reload();
            });
        }
    });

    // Hide modal on Cancel button click
    $("#btnCancel").on("click", function () {
        $("#myModal").hide();
    });

    // Handle edit button click event
    $("#tabelsiswa tbody").on('click', '#btnEdit', function () {
        $("#myModal").show();
        $("#titel1").hide();
        $("#titel2").show();
        $("#nis").prop('disabled',true); 
        page="tampil";
        
        var baris = $(this).closest('tr');
        var nis = baris.find("td:eq(0)").text();
        $.post("/nilai/SiswaCtr",{
           page: page,
           nis: nis
       },function(data, status){
           $("#nis").val(data.nis);
           $("#nama").val(data.nama);
           $("#jenkel").val(data.jenkel);
           $("#telepon").val(data.telepon);
           $("#alamat").val(data.alamat);
       });
      page="edit";
    });

    // Handle delete button click event
    $("#tabelsiswa tbody").on('click', '#btnDel', function () {
        // Implement your delete logic here
        var baris = $(this).closest('tr');
        var nis = baris.find("td:eq(0)").text();
        var nama = baris.find("td:eq(1)").text();
        page = "hapus";
       
        if(confirm("Anda yakin data: ' "+nis +" - " +nama +" ' akan dihapus ?")){
            $.post("/nilai/SiswaCtr",{
                page: page,
                nis: nis
            },function(data, status){
                    alert(data);
                    location.reload();
            });
        }
    });
});