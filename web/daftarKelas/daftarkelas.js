$(document).ready(function () {

    var nis, kodekelas, tahun;
    
    function getInputValue(){
        nis = $("#nis").val();
        kodekelas = $("#kodekelas").val();
        tahun = $("#tahun").val();
    }
    //tambah
    $("#btnAdd").click( function(){
        $("#myModal").show();
        $("#titel1").show();
        $("#titel2").hide();
        $("#kodekelas").prop('disabled',false);
        page = 'nis';
        $.post("/nilai/daftarkelasCtr", 
           {
               page: page
           },function(data, status){
              $.each(data, function(index, value){
                 $("#nis").append($("<option>").text(value[0]+" - "+value[1]).val(value[0])); 
              });
           }
        );
        page = "kodekelas";
        $.post("/nilai/daftarkelasCtr", 
           {
               page: page
           },function(data, status){
              $.each(data, function(index, value){
                 $("#kodekelas").append($("<option>").text(value[0]+" - "+value[1]).val(value[0])); 
              });
           }
           );
        for(var i = 2000; i < 2100; i ++){
            $("#tahun").append($("<option>").text(i+"/"+(i+1)).val(i+"/"+(i+1)));
        }
        page = "tambah";
    });
    //hapus
    $("#tabeldaftarkelas tbody").on('click','#btnDel', function(){
       var baris = $(this).closest('tr');
       var nis = baris.find("td:eq(0)").text();
       var nama = baris.find("td:eq(1)").text();
       page = "hapus";
       
       if(confirm("Anda yakin data: ' "+nis +" - " +nama +" ' akan dihapus ?")){
           $.post("/nilai/daftarkelasCtr", 
           {
               page: page,
               nis: nis
           },
               function(data, status){
                   alert(data);
                   location.reload();
               }
           );
       }
    });
    
    $("#tabeldaftarkelas tbody").on('click','#btnEdit', function(){
        $("#myModal").show();
        $("#titel1").hide();
        $("#titel2").show();
        $("#nis").prop('disabled',true);
         page = 'nis';
        $.post("/nilai/daftarkelasCtr", 
           {
               page: page
           },function(data, status){
              $.each(data, function(index, value){
                 $("#nis").append($("<option>").text(value[0]+" - "+value[1]).val(value[0])); 
              });
           }
        );
        page = "kodekelas";
        $.post("/nilai/daftarkelasCtr", 
           {
               page: page
           },function(data, status){
              $.each(data, function(index, value){
                 $("#kodekelas").append($("<option>").text(value[0]+" - "+value[1]).val(value[0])); 
              });
           }
           );
        for(var i = 2000; i < 2100; i ++){
            $("#tahun").append($("<option>").text(i+"/"+(i+1)).val(i+"/"+(i+1)));
        }
        page = "tampil";
        var baris = $(this).closest('tr');
       var nis = baris.find("td:eq(0)").text();
       $.post("/nilai/daftarkelasCtr",
       {
           page: page,
           nis: nis
       },
       function(data, status){
           $("#nis").val(data.nis);
           $("#kodekelas").val(data.kodekelas);
           $("#tahun").val(data.tahunmapel);
       }
      );
      page="edit";
    });
    
    $("#btnSave").on('click', function(){
       getInputValue();
       if(nis===""){
           alert("Silahkan Pilih Siswa");
       }
       else if(kodekelas===""){
            alert("Silahkan Pilih Kelas");
        }
        else if(tahun === ""){
            alert("silahkan Pilih Tahun");
        }
        else{
            $.post("/nilai/daftarkelasCtr",
            {
                page:page,
                nis: nis,
                kodekelas:kodekelas,
                tahun: tahun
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
        url: "/nilai/daftarkelasCtr",
        method: "GET",
        dataType: "json",
        success: function (data) {
            $("#tabeldaftarkelas").dataTable({
                serverside: true,
                processing: true,
                data: data,
                sort: true,
                searching: true,
                paging: true,
                columns: 
                [
                    { 'data': 'nis', 'name': 'nis', 'type': 'string' },
                    { 'data': 'nama' },
                    { 'data': 'kodekelas' },
                    { 'data': 'namakelas' },
                    { 'data': 'tahunmapel' },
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