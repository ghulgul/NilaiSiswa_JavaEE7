/* 
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
$(document).ready(function () {

    // AJAX to get data from the controller
    $.ajax({
        url: "/nilai/MapelCtr",
        method: "GET",
        dataType: "json",
        success: function (data) {
            $("#tabelmapel").dataTable({
                serverside: true,
                processing: true,
                data: data,
                sort: true,
                searching: true,
                paging: true,
                columns: [
                    { 'data': 'id', 'name': 'id', 'type': 'string' },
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
    var id, nama, page;

    // Procedure menyimpan value dari HTML ke variabel global
    function getInputValue() {
        id = $("#id").val();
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
        if (id === "") {
            alert("ID Mapel harus diisi").focus();
        } else if (nama === "") {
            alert("Nama Mapel harus diisi").focus();
        } else {
            // Langsung kirim value ke controller
            $.post("/nilai/MapelCtr", {
                page: page,
                id: id,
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
        $("#myModal").hide();
    });

    // Handle edit button click event
    $("#tabelmapel tbody").on('click', '#btnEdit', function () {
        $("#myModal").show();
        $("#titel1").hide();
        $("#titel2").show();
        $("#kode").prop('disabled',true); 
        page="tampil";
        
        var baris = $(this).closest('tr');
        var id = baris.find("td:eq(0)").text();
        $.post("/nilai/MapelCtr",{
           page: page,
           id: id
       },function(data, status){
           $("#id").val(data.id);
           $("#nama").val(data.nama);
       });
      page="edit";
    });

    // Handle delete button click event
    $("#tabelmapel tbody").on('click', '#btnDel', function () {
        // Implement your delete logic here
        var baris = $(this).closest('tr');
        var id = baris.find("td:eq(0)").text();
        var nama = baris.find("td:eq(1)").text();
        page = "hapus";
       
        if(confirm("Anda yakin data: ' "+ id +" - " +nama +" ' akan dihapus ?")){
            $.post("/nilai/MapelCtr",{
                page: page,
                id: id
            },function(data, status){
                    alert(data);
                    location.reload();
            });
        }
    });
});