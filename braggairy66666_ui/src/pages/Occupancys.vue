<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card class="card-plain">
          <!-- <template slot="header">
            <h4 class="card-title">Table on Plain Background</h4>
            <p class="category">Here is a subtitle for this table</p>
          </template>-->
          <div class="table-full-width text-left">
            <occupancy-table
            v-if="occupancys && occupancys.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:occupancys="occupancys"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-occupancys="getAllOccupancys"
             >

            </occupancy-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import OccupancyTable from "@/components/OccupancyTable";
import OccupancyService from "../services/OccupancyService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    OccupancyTable,
  },
  data() {
    return {
      occupancys: [],
	  totalElements: 0,
      page: 0,
      searchQuery: '',     
      table1: {
        title: "Simple Table",
        columns: [...tableColumns],
        data: [...tableData],
      },
    };
  },
  methods: {
    async getAllOccupancys(sortBy='occupancyId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await OccupancyService.getAllOccupancys(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.occupancys.length) {
					this.occupancys = response.data.occupancys;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching occupancys:", error);
        }
        
      } catch (error) {
        console.error("Error fetching occupancy details:", error);
      }
    },
  },
  mounted() {
    this.getAllOccupancys();
  },
  created() {
    this.$root.$on('searchQueryForOccupancysChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllOccupancys();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllOccupancys('occupancyId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
