<template>   
    <el-container>
        <el-header>
            <div class="nav-bar">
                <span class="name">PickUpCourse</span>
  
     

                <div class="nav-actions">
                    <el-button class="login" type="primary" size="large" @click="toLogin">Login / Register</el-button>
                </div>
            </div>
        </el-header>
  </el-container>
  </template>



<script setup>
    import { useRouter } from 'vue-router';
    const router = useRouter();
    const toLogin = () =>{
        router.push('/login'); 
    }



</script>

<style >

    .nav-bar {
    display: flex;
    justify-content: space-between;
    align-items: center;
    padding: 30px 40px;
    }


    .name {

        padding-right: 20px;
        font-size: 24px;
        font-weight: bold;
        color: #409eff; 
        border-right:2px solid rgb(133, 133, 133);
    }


    .nav-actions {
    display: flex;
    align-items: center;
    }

    .login{

        font-weight: bold;
    }

</style>