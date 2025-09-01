/* 
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
$(document).ready(function () {

    // AJAX to get data from the controller
    $.ajax({
        url: "/nilai/JurusanCtr",
        method: "GET",
        dataType: "json",
        success: function (data) {
            $("#tabeljurusan").dataTable({
                serverside: true,
                processing: true,
                data: data,
                sort: true,
                searching: true,
                paging: true,
                columns: [
                    { 'data': 'kode', 'name': 'kode', 'type': 'string' },
                    { 'data': 'nama' },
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
    var kode, nama, page;

    // Procedure menyimpan value dari HTML ke variabel global
    function getInputValue() {
        kode = $("#kode").val();
        nama = $("#nama").val();
    }

    // Procedure Tambah Data
    $('#btnAdd').click(function () {
        $("#myModal").show();
        $("#titel1").show();
        $("#titel2").hide();
        $("#kode").prop('disabled', false);
        page="tambah";
    });

    // MENTIMPAN DATA
    $("#btnSave").on("click", function () {
        getInputValue();
        // Validasi jika kosong
        if (kode === "") {
            alert("Kode jurusan harus diisi").focus();
        } else if (nama === "") {
            alert("Nama jurusan harus diisi").focus();
        } else {
            // Langsung kirim value ke controller
            $.post("/nilai/JurusanCtr", {
                page: page,
                kode: kode,
                nama: nama
            }, function (data, status) {
                // Jika pengiriman data sukses, tampilkan respon yang dikirim kontroller
                alert(data);
                location.reload();
            });
        }
    });

    // Hide modal on Cancel button click
    $("#btnCancel").on("click", function () {
        kode.val("");
        nama.val("");
        page="tampil";
        $("#myModal").hide();
    });

    // Handle edit button click event
    $("#tabeljurusan tbody").on('click', '#btnEdit', function () {
        $("#myModal").show();
        $("#titel1").hide();
        $("#titel2").show();
        $("#kode").prop('disabled',true); 
        page="tampil";
        
        var baris = $(this).closest('tr');
        var kode = baris.find("td:eq(0)").text();
        $.post("/nilai/JurusanCtr",{
           page: page,
           kode: kode
       },function(data, status){
           $("#kode").val(data.kode);
           $("#nama").val(data.nama);
       });
      page="edit";
    });

    // Handle delete button click event
    $("#tabeljurusan tbody").on('click', '#btnDel', function () {
        // Implement your delete logic here
        var baris = $(this).closest('tr');
        var kode = baris.find("td:eq(0)").text();
        var nama = baris.find("td:eq(1)").text();
        page = "hapus";
       
        if(confirm("Anda yakin data: ' "+kode +" - " +nama +" ' akan dihapus ?")){
            $.post("/nilai/JurusanCtr",{
                page: page,
                kode: kode
            },function(data, status){
                    alert(data);
                    location.reload();
            });
        }
    });
});