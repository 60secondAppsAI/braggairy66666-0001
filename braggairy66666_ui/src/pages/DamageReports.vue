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
            <damageReport-table
            v-if="damageReports && damageReports.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:damageReports="damageReports"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-damage-reports="getAllDamageReports"
             >

            </damageReport-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import DamageReportTable from "@/components/DamageReportTable";
import DamageReportService from "../services/DamageReportService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    DamageReportTable,
  },
  data() {
    return {
      damageReports: [],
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
    async getAllDamageReports(sortBy='damageReportId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await DamageReportService.getAllDamageReports(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.damageReports.length) {
					this.damageReports = response.data.damageReports;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching damageReports:", error);
        }
        
      } catch (error) {
        console.error("Error fetching damageReport details:", error);
      }
    },
  },
  mounted() {
    this.getAllDamageReports();
  },
  created() {
    this.$root.$on('searchQueryForDamageReportsChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllDamageReports();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllDamageReports('damageReportId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
