  $(document).ready(function() {
      
            var username,password,level, page;

            function getInputValue(){
                username = $("#username").val();
                password = $("#password").val();
                level = $("#level").children("option:selected").val();
            }

            //procedure tambah data    
            $('#btnAdd').click( function () {
                $("#myModal").show();
                $("#titel1").show();
                $("#titel2").hide();
                $("#username").prop('disabled',false);
                page = "tambah"; 
            });
            
            //procedure hapus data
            $("#tabeluser tbody").on('click', '#btnDel', function() {
               var baris = $(this).closest('tr');
               var username = baris.find("td:eq(0)").text();
       
               page = "hapus";
               
               if(confirm("Anda yakin data: '" +username+" ' akan dihapus ?")) {
                   $.post("/nilai/UserCtr",
                   {
                       page:page,
                       username:username
                   },
                        function(data, status){
                            alert(data);
                            location.reload();
                        }
                    );
               }
            });
            
            //procedure edit data
            $("#tabeluser tbody").on('click','#btnEdit', function() {
                $("#myModal").show();
                $("#titel1").hide();
                $("#titel2").show();
                $("#username").prop('disabled', true);
                
                page = "tampil";
                
                var baris = $(this).closest('tr');
                var username = baris.find("td:eq(0)").text();
                
                $.post("/nilai/UserCtr",
                {
                    page:page,
                    username:username
                },
                    function(data,status){
                        $("#username").val(data.username);
                        $("#password").val(data.password);
                        $("#level").val(data.level);
                    }
                );
                page = "edit";
            });


            //Menyimpan Data
            $("#btnSave").on("click", function (){
               getInputValue();
               if(username === ""){
                   alert("USERNAME HARUS DIISI");
                   $('#username').focus();
               }else if(password === ""){
                   alert("PASSWORD HARUS DIISI");
                   $('#password').focus();
               }else{
                   $.post("/nilai/UserCtr",
                   {
                       page: page,
                       username:username,
                       password: password,
                       level: level,
                   },
                   function(data, status){
                       alert(data);
                       location.reload();
                   }
                  );
               }
            });

            //TOMBOL BATAL
            $("#btnCancel").on("click", function () {
                $("#myModal").hide();
            });
            
            $.ajax({
                url: "/nilai/UserCtr",
                method: "GET",
                dataType: "json",

                success: 
                   function(data){
                    $("#tabeluser").dataTable({
                        serverside: true,
                        processing: true,
                        data: data,
                        sort: true,
                        searching: true,
                        paging: true,
                        columns: [
                            {'data': 'username', 'name': 'username', 'type': 'string'},
                            {'data': 'password'},
                            {'data': 'level'},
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