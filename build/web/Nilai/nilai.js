  $(document).ready(function() {
      
            var kodejurusan,kodekelas,nis,idmapel,nilai,tahun,predikat, page;
            var a;
            function getInputValue(){
                kodejurusan = $("#kdJurusan").children("option:selected").val();
                kodekelas = $("#kdKelas").children("option:selected").val();
                nis = $("#nis").children("option:selected").val();
                idmapel = $("#idmapel").children("option:selected").val();
                nilai = $("#nilai").val();
                tahun = $("#tahun").children("option:selected").val();
                if(nilai >= 80){
                     predikat = "A";
                }else if(nilai >=70){
                    predikat = "B";
                }else{
                    predikat = "C";
                }
               
            }
            
            //kodejurusan
            $.ajax({
                url: "/nilai/JurusanCtr",
                method: "GET",
                dataType: "json",

                success: 
                   function(data1){
                    var selectJurusan = document.getElementById("kdJurusan");
        
                    // Menambahkan opsi-opsi baru ke dalam elemen select
                    data1.forEach(function(jurusan) {
                    var option = document.createElement("option");
                    option.value = jurusan.kode;
                    option.text = jurusan.kode;
                    selectJurusan.appendChild(option);
                    
                });
                }
            });
            //kodekelas
            $("#kdJurusan").change(function() {
                getInputValue();
                $("#kdKelas").empty();
                $("#kdKelas").append($("<option>").text("--- Pilih Kelas ---"));
                $("#nis").empty();
                $("#nis").append($("<option>").text("--- Pilih Siswa ---"));
                  $.ajax({
                    url: "/nilai/kelasCtr",
                    method: "GET",
                    dataType: "json",
                    data:{
                        kodejurusan: kodejurusan,
                        page: "kelas"
                    },
                    success: 
                        function(data){
                            var selectKDKelas = document.getElementById("kdKelas");
        
                // Menambahkan opsi-opsi baru ke dalam elemen select
                            data.forEach(function(val) {
                                console.log(val);
                                var option = document.createElement("option");
                                option.value = val[0];
                                option.text = val[0] + " - " + val[1];
                                selectKDKelas.appendChild(option);
                            });
                        }
                });
            
            });
          
            $("#kdKelas").change(function() {
                getInputValue();
                $("#nis").empty();
                $("#nis").append($("<option>").text("--- Pilih Siswa ---"));
                $.ajax({
            url: "/nilai/daftarkelasCtr",
            method: "GET",
            data:{
                kodekelas: kodekelas,
                page: "nilai"
            },
            dataType: "json",

            success: 
                function(data2){
                var selectNis = document.getElementById("nis");
        
                // Menambahkan opsi-opsi baru ke dalam elemen select
                data2.forEach(function(val) {
                    var option = document.createElement("option");
                    option.value = val[0];
                    option.text = val[0]+' - '+ val[1];
                    selectNis.appendChild(option);
                });
                }
            });
            });
            //nis
            
            
            //idmapel
            $.ajax({
            url: "/nilai/MapelCtr",
            method: "GET",
            dataType: "json",

            success: 
                function(data2){
                var selectidMapel = document.getElementById("idmapel");
        
                // Menambahkan opsi-opsi baru ke dalam elemen select
                data2.forEach(function(val) {
                    var option = document.createElement("option");
                    option.value = val.id;
                    option.text = val.id+' - '+ val.nama;
                    selectidMapel.appendChild(option);
                });
                }
            });
            
            
            //procedure tambah data    
            $('#btnAdd').click( function () {
                $("#myModal").show();
                $("#titel1").show();
                $("#titel2").hide();
                $("#nis").prop('disabled',false);
                $("#predikat").prop('disabled',true);
                for(var i = 2000; i < 2100; i ++){
                    $("#tahun").append($("<option>").text(i+"/"+(i+1)).val(i+"/"+(i+1)));
                }
                page = "tambah"; 
            });
            
            //procedure hapus data
            $("#tabelnilai tbody").on('click', '#btnDel', function() {
               var baris = $(this).closest('tr');
               var nis = baris.find("td:eq(2)").text();
               var idmapel = baris.find("td:eq(3)").text();
       
               page = "hapus";
               
               if(confirm("Anda yakin data: '" +nis+" ' akan dihapus ?")) {
                   $.post("/nilai/NilaiCtr",
                   {
                       page:page,
                       nis:nis,
                       idmapel: idmapel
                   },
                        function(data, status){
                            alert(data);
                            location.reload();
                        }
                    );
               }
            });
            
            //procedure edit data
            $("#tabelnilai tbody").on('click','#btnEdit', function() {
                $("#myModal").show();
                $("#titel1").hide();
                $("#titel2").show();
                $("#nis").prop('disabled', true);
                $("#kdJurusan").prop('disabled', true);
                $("#kdKelas").prop('disabled', true);
                 $("#idmapel").prop('disabled', true);
                $("#predikat").prop('disabled', true);
                
                page = "tampil";
                
                var baris = $(this).closest('tr');
                var nis = baris.find("td:eq(2)").text();
                var idmapel = baris.find("td:eq(3)").text();
                var kdjurusan  = baris.find("td:eq(0)").text();
                var kdkelas = baris.find("td:eq(1)").text();
                console.log(kdkelas);
                
                $.ajax({
                    url: "/nilai/kelasCtr",
                    method: "GET",
                    dataType: "json",
                    data:{
                        kodejurusan: kdjurusan,
                        page: "kelas"
                    },
                    success: 
                        function(data){
                            var selectKDKelas = document.getElementById("kdKelas");
        
                // Menambahkan opsi-opsi baru ke dalam elemen select
                            data.forEach(function(val) {
                                var option = document.createElement("option");
                                option.value = val[0];
                                option.text = val[0] + " - " + val[1];
                                selectKDKelas.appendChild(option);
                            });
                        }
                });
            
                
                $.ajax({
            url: "/nilai/daftarkelasCtr",
            method: "GET",
            data:{
                kodekelas: kdkelas,
                page: "nilai"
            },
            dataType: "json",

            success: 
                function(data2){
                var selectNis = document.getElementById("nis");
        
                // Menambahkan opsi-opsi baru ke dalam elemen select
                data2.forEach(function(val) {
                    var option = document.createElement("option");
                    option.value = val[0];
                    option.text = val[0]+' - '+ val[1];
                    selectNis.appendChild(option);
                });
                }
            });
                
                
                for(var i = 2000; i < 2100; i ++){
                    $("#tahun").append($("<option>").text(i+"/"+(i+1)).val(i+"/"+(i+1)));
                }
                    $.post("/nilai/NilaiCtr",
                    {
                        page:page,
                        nis:nis,
                        idmapel: idmapel
                    },
                        function(data1,status){
                            $("#kdJurusan").val(data1.kodejurusan);
                            $("#kdKelas").val(data1.kodekelas);
                            $("#nis").val(data1.nis);
                            $("#idmapel").val(data1.idmapel);
                            $("#nilai").val(data1.nilaisiswa);
                            $("#tahun").val(data1.tahun);
                            $("#predikat").val(data1.predikat);
                        }
                    );
                    page = "edit";
            });


            //Menyimpan Data
            $("#btnSave").on("click", function (){
               getInputValue();
              
                   $.post("/nilai/NilaiCtr",
                   {
                       page: page,
                       kodejurusan:kodejurusan,
                       kodekelas:kodekelas,
                       nis:nis,
                       idmapel:idmapel,
                       nilaisiswa:nilai,
                       tahun:tahun,
                       predikat:predikat                    
                   },
                   function(data, status){
                       alert(data);
                       location.reload();
                   }
                  );
               
            });

            //TOMBOL BATAL
            $("#btnCancel").on("click", function () {
                $("#myModal").hide();
            });
            
            $.ajax({
                url: "/nilai/NilaiCtr",
                method: "GET",
                dataType: "json",

                success: 
                   function(data){
                    $("#tabelnilai").dataTable({
                        serverside: true,
                        processing: true,
                        data: data,
                        sort: true,
                        searching: true,
                        paging: true,
                        columns: [
                            {'data': 'kodejurusan', 'name': 'kodejurusan', 'type': 'string'},
                            {'data': 'kodekelas'},
                            {'data': 'nis'},
                            {'data': 'idmapel'},
                            {'data': 'nilaisiswa'},
                            {'data': 'tahun'},
                            {'data': 'predikat'},
                            {'data': null, 'className': 'dt-right', 'mRender': function(o){
                                return "<a class='btn btn-outline-success btn-sm' id='btnEdit'>EDIT</a>"
                                        +"&nbsp;&nbsp;&nbsp;"
                                        +"<a class='btn btn-outline-danger btn-sm' id='btnDel'>HAPUS</a>";                            
                            }}
                        ]
                    });
                }
            });
});