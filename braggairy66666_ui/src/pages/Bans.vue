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
            <ban-table
            v-if="bans && bans.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:bans="bans"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-bans="getAllBans"
             >

            </ban-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import BanTable from "@/components/BanTable";
import BanService from "../services/BanService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    BanTable,
  },
  data() {
    return {
      bans: [],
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
    async getAllBans(sortBy='banId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await BanService.getAllBans(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.bans.length) {
					this.bans = response.data.bans;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching bans:", error);
        }
        
      } catch (error) {
        console.error("Error fetching ban details:", error);
      }
    },
  },
  mounted() {
    this.getAllBans();
  },
  created() {
    this.$root.$on('searchQueryForBansChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllBans();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllBans('banId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
