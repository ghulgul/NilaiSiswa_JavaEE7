$(document).ready(function()
{
    //variabel global menyimpan value yang akan dikirim ke controller
    var username, password, page;
    //procedure menyimpan value dari html ke variabel global
    function getInputValue(){
        username = $("#username").val();
        password = $("#password").val();
    }
    //MENYIMPAN DATA
    $('#btnLogin').on('click',function(){    //event click tombol save
        getInputValue();
        page="login";
          //langsung kirim value ke controller
        $.post("/nilai/LoginCtr",
        {
            //parameter dan parameter value yg akan dikirim ke controller
            page: page,
            username: username,
            password: password
        },
        function (data, status){        //jika pengiriman data sukses
            if(data.username !== username && data.password !== password)
                alert("Username or Password Is Wrong!");
            else{
                if(data.level === "admin"){
                    window.location.href="http://localhost:8080/nilai/Menu/menu.html";
                }else if(data.level === "guru"){
                    window.location.href="http://localhost:8080/nilai/MenuGuru/menu.html";
                }else{
                    alert("murid tidak dapat memasuki halaman");
                }
            }
            
        }
        );
    });
});