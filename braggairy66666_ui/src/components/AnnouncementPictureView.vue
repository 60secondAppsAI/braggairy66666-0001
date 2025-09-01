<template> 


    <div>
        <div class="row card-container">
            <div class="col announcement-card" v-for="announcement in announcements" :key="announcement.announcementId">
                <div class="announcement-info">
                
                         <div class="announcement-image">
                            <img :src="require('@/assets/a01.png')" alt="Announcement image" class="announcement-img" />
                        </div>

        		<div class="announcement-name"><a :href="'#announcement/' +  announcement.announcementId"  target="_blank" class="announcement-link">{{ announcement.message }}</a></div>
		  	  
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
        announcements: Array,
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

.announcement-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.announcement-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.announcement-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.announcement-info {
    margin-top: 0px;
}

.announcement-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.announcement-details p {
    margin-top: 0px;
    text-align: left;
}

.announcement-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.announcement-image {
	height: 200px;

}

.announcement-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
