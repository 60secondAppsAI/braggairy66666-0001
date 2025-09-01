<template> 


    <div>
        <div class="row card-container">
            <div class="col ban-card" v-for="ban in bans" :key="ban.banId">
                <div class="ban-info">
                
                         <div class="ban-image">
                            <img :src="require('@/assets/a01.png')" alt="Ban image" class="ban-img" />
                        </div>

        		<div class="ban-name"><a :href="'#ban/' +  ban.banId"  target="_blank" class="ban-link">{{ ban.reason }}</a></div>
		  	        		<div class="ban-detail">{{ ban.untilDate }}</div>
	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        bans: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.ban-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.ban-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.ban-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.ban-info {
    margin-top: 0px;
}

.ban-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.ban-details p {
    margin-top: 0px;
    text-align: left;
}

.ban-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.ban-image {
	height: 200px;

}

.ban-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
