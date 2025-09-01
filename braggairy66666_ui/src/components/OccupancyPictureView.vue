<template> 


    <div>
        <div class="row card-container">
            <div class="col occupancy-card" v-for="occupancy in occupancys" :key="occupancy.occupancyId">
                <div class="occupancy-info">
                
                         <div class="occupancy-image">
                            <img :src="require('@/assets/a01.png')" alt="Occupancy image" class="occupancy-img" />
                        </div>

        		<div class="occupancy-name"><a :href="'#occupancy/' +  occupancy.occupancyId"  target="_blank" class="occupancy-link">{{ occupancy.maxGuests }}</a></div>
		  	  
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
        occupancys: Array,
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

.occupancy-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.occupancy-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.occupancy-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.occupancy-info {
    margin-top: 0px;
}

.occupancy-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.occupancy-details p {
    margin-top: 0px;
    text-align: left;
}

.occupancy-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.occupancy-image {
	height: 200px;

}

.occupancy-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
