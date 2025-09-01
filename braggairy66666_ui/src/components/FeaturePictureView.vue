<template> 


    <div>
        <div class="row card-container">
            <div class="col feature-card" v-for="feature in features" :key="feature.featureId">
                <div class="feature-info">
                
                         <div class="feature-image">
                            <img :src="require('@/assets/a01.png')" alt="Feature image" class="feature-img" />
                        </div>

        		<div class="feature-name"><a :href="'#feature/' +  feature.featureId"  target="_blank" class="feature-link">{{ feature.title }}</a></div>
		  	        		<div class="feature-detail">{{ feature.description }}</div>
	  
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
        features: Array,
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

.feature-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.feature-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.feature-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.feature-info {
    margin-top: 0px;
}

.feature-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.feature-details p {
    margin-top: 0px;
    text-align: left;
}

.feature-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.feature-image {
	height: 200px;

}

.feature-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
