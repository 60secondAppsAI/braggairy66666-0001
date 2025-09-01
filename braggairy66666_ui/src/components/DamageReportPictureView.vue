<template> 


    <div>
        <div class="row card-container">
            <div class="col damageReport-card" v-for="damageReport in damageReports" :key="damageReport.damageReportId">
                <div class="damageReport-info">
                
                         <div class="damageReport-image">
                            <img :src="require('@/assets/a01.png')" alt="DamageReport image" class="damageReport-img" />
                        </div>

        		<div class="damageReport-name"><a :href="'#damageReport/' +  damageReport.damageReportId"  target="_blank" class="damageReport-link">{{ damageReport.description }}</a></div>
		  	  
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
        damageReports: Array,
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

.damageReport-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.damageReport-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.damageReport-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.damageReport-info {
    margin-top: 0px;
}

.damageReport-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.damageReport-details p {
    margin-top: 0px;
    text-align: left;
}

.damageReport-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.damageReport-image {
	height: 200px;

}

.damageReport-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
