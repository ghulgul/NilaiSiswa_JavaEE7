$(document).ready(function () {

    var kodejurusan, kodekelas, namakelas;
    
    function getInputValue(){
        kodejurusan = $("#kode").val();
        kodekelas = $("#kodekelas").val();
        namakelas = $("#namakelas").val();
    }
    //tambah
    $("#btnAdd").click( function(){
        $("#myModal").show();
        $("#titel1").show();
        $("#titel2").hide();
        $("#kodekelas").prop('disabled',false);
        page = 'coba';
        $.post("/nilai/kelasCtr", 
           {
               page: page
           },function(data, status){
              $.each(data, function(index, value){
                 $("#kode").append($("<option>").text(index).val(index)); 
              });
           }
           );
        page = "tambah";
    });
    //hapus
    $("#tabelkelas tbody").on('click','#btnDel', function(){
       var baris = $(this).closest('tr');
       var kodekelas = baris.find("td:eq(1)").text();
       var namakelas = baris.find("td:eq(2)").text();
       page = "hapus";
       
       if(confirm("Anda yakin data: ' "+kodekelas +" - " +namakelas +" ' akan dihapus ?")){
           $.post("/nilai/kelasCtr", 
           {
               page: page,
               kodekelas: kodekelas
           },
               function(data, status){
                   alert(data);
                   location.reload();
               }
           );
       }
    });
    
    $("#tabelkelas tbody").on('click','#btnEdit', function(){
        $("#myModal").show();
        $("#titel1").hide();
        $("#titel2").show();
        $("#kodekelas").prop('disabled',true);
        page = 'coba';
        $.post("/nilai/kelasCtr", 
           {
               page: page
           },function(data, status){
              $.each(data, function(index, value){
                 $("#kode").append($("<option>").text(value).val(value)); 
              });
           }
           );
        page = "tampil";
        var baris = $(this).closest('tr');
       var kodekelas = baris.find("td:eq(1)").text();
       $.post("/nilai/kelasCtr",
       {
           page: page,
           kodekelas: kodekelas
       },
       function(data, status){
           $("#kode").val(data.kode);
           $("#kodekelas").val(kodekelas);
           $("#namakelas").val(data.namakelas);
       }
      );
      page="edit";
    });
    
    $("#btnSave").on('click', function(){
       getInputValue();
       if(kodejurusan===""){
           alert("kode jurusan harus diisi");
           $("#kode").focus();
       }
       else if(namakelas===""){
            alert("Nama jurusan harus diisi");
            $("#namakelas").focus();
        }else{
            $.post("/nilai/kelasCtr",
            {
                page:page,
                kode:kodejurusan,
                kodekelas:kodekelas,
                namakelas:namakelas
                
            },function(data, status){
                alert(data);
                location.reload();
            }
          );
        }
       });

    
    $("#btnCancel").on('click', function(){
       $("#myModal").hide(); 
    });
    
    
    
    
    // AJAX to get data from the controller
    $.ajax({
        url: "/nilai/kelasCtr",
        method: "GET",
        dataType: "json",
        success: function (data) {
            $("#tabelkelas").dataTable({
                serverside: true,
                processing: true,
                data: data,
                sort: true,
                searching: true,
                paging: true,
                columns: 
                [
                    { 'data': 'kode', 'name': 'kode', 'type': 'string' },
                    { 'data': 'kodekelas' },
                    { 'data': 'namakelas' },
                    {'data': null, 'className': 'dt-right',
                      'mRender': function (o) {
                       return "<a class='btn btn-outline-success btn-sm'"
                               +"id='btnEdit'>EDIT</a>" 
                               +"&nbsp;&nbsp;" 
                               +"<a class='btn btn-outline-danger btn-sm'"
                               +"id='btnDel'>HAPUS</a>";
                        }
                    }
                ]
            });
        }
    });
});