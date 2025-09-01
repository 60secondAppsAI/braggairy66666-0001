
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Feedbacks</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalFeedbacks = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalFeedbacks">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add Feedback</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="FeedbackId" type="text" placeholder="Enter FeedbackId" v-model="feedbackToAdd.feedbackId"></base-input>
  <base-input label="Content" type="text" placeholder="Enter Content" v-model="feedbackToAdd.content"></base-input>
  <base-input label="CreatedDate" type="text" placeholder="Enter CreatedDate" v-model="feedbackToAdd.createdDate"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">Feedbacks</span>
          <span>({{this.totalElements}})</span>
          <span><a-pagination
				      :current="pagination.current"
				      :total="pagination.total"
				      :pageSize="pagination.pageSize"
				      @change="onTableChange"
				      show-size-changer
				      :pageSizeOptions="['5','10', '20', '30', '40']"
				      @showSizeChange="handleSizeChange"
				    /></span>
</div>
			<div class="toggle-view">
				<base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
			</div>

          <!-- Conditionally render the view based on the 'isTableView' flag -->
          <div v-if="isTableView">
            <!-- Render the existing Table View -->
            <a-table :columns="columnsBound" :data-source="feedbacks" :row-key="record => record.FeedbackId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="feedbackId" slot-scope="dataIndex">
	              	<router-link  :to="`/feedback/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
	              </template>



             <template slot="lastModified" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="createdOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="endedOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="blackOutStartDate" slot-scope="dataIndex">
              	{{ formatDate(dataIndex) }}
              </template>
            </a-table>
          </div>
          <div v-else>
            <!-- Render the Picture View  -->
            <FeedbackPictureView :feedbacks="feedbacks" />
          </div>

        </card>
      </div>
    </div>

  </div>
</template>

<script>
import Modal from "@/components/Modal";
import BaseButton from "@/components/BaseButton";
import BaseInput from "@/components/BaseInput";
import NotificationTemplate from "@/pages/Notifications/NotificationTemplate";
import { Card } from "@/components/Card";
import FeedbackService from "../services/FeedbackService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import FeedbackPictureView from './FeedbackPictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const feedbacksColumns = [
  "feedbackId",
  "feedbackId"
]

export default {
  props: {
    feedbacks: {
      type: Array,
      required: true,
    },
    totalElements: {
      type: Number,
      required: true,
    },
    page: {
      type: Number,
      required: true,
    },
  },
  components: {
    Card,
    Modal,
    BaseButton,
    BaseInput,
    Table,

    Pagination,
    FeedbackPictureView
  },

  data() {
    return {
      modalFeedbacks: false,
        isTableView: false,

      columns: [
        {
          title: 'Feedback Id',
		dataIndex: 'feedbackId',
          visible: true,
          scopedSlots: { customRender: 'feedbackId' },
          sorter: true
          //sorter: (a, b) => a.feedbackId - b.feedbackId,
          //sorter: (a, b) => a.feedbackId.localeCompare(b.feedbackId),
        },
        {
          title: 'Content',
		dataIndex: 'content',
          visible: true,
          scopedSlots: { customRender: 'content' },
          sorter: true
          //sorter: (a, b) => a.content - b.content,
          //sorter: (a, b) => a.content.localeCompare(b.content),
        },
        {
          title: 'Created Date',
		dataIndex: 'createdDate',
          visible: true,
          scopedSlots: { customRender: 'createdDate' },
          sorter: true
          //sorter: (a, b) => a.createdDate - b.createdDate,
          //sorter: (a, b) => a.createdDate.localeCompare(b.createdDate),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} feedbacks`,
			},

			feedbacks: [],
			feedbackToAdd: {},

			feedbacksTable: {
				columns: [...feedbacksColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'feedbackId',           // Column to sort by
			sortOrder: 'desc',     // Sort order (asc or desc)
			searchQuery: '',      // Search query
			searchLoading: false, // Initialize searchLoading property

			requestPageSize: null,
			requestPage: null,
		};
	},

	watch: {
		searchQuery: {
			handler: "handleSearchQueryChanged", // Call the fetchData method when searchQuery changes
			immediate: true, // Trigger immediately when the component is mounted
		},
		page(newPage) {
			this.pagination.current = newPage;
		},
		totalElements(newTotal) {
			this.pagination.total = newTotal;
		},
		pageSize(newSize) {
			this.pagination.pageSize = newSize;
		},
	},

	methods: {

		formatDate,
		formatTime,
	    formatCurrency,
		onTableChange,
		handleSizeChange,
		toggleView,
		initializeColumns,
  
		handleSearchQueryChanged() {
			console.log("handleSearchQueryChanged CALLED FROM @search")
			this.$root.$emit('searchQueryForFeedbacksChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderFeedbacksTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let feedbacksTableData = [];
			for (let i = 0; i < this.feedbacks.length; i++) {
				feedbacksTableData.push({
					id: i,
					feedbackId: this.feedbacks[i].feedbackId,
					feedbackId: this.feedbacks[i].feedbackId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-feedbacks', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
		},

	    routingToPropertyDetail(id) {
	      this.$router.push({ name: 'PropertyDetail', params: { propertyId: id.toString() }})
	    },
	    routingToUserDetail(id) {
	      this.$router.push({ name: 'UserDetail', params: { userId: id.toString() }})
	    },
	    routingToBookingDetail(id) {
	      this.$router.push({ name: 'BookingDetail', params: { bookingId: id.toString() }})
	    },
	    routingToPaymentDetail(id) {
	      this.$router.push({ name: 'PaymentDetail', params: { paymentId: id.toString() }})
	    },
	    routingToReviewDetail(id) {
	      this.$router.push({ name: 'ReviewDetail', params: { reviewId: id.toString() }})
	    },
	    routingToImageDetail(id) {
	      this.$router.push({ name: 'ImageDetail', params: { imageId: id.toString() }})
	    },
	    routingToFeatureDetail(id) {
	      this.$router.push({ name: 'FeatureDetail', params: { featureId: id.toString() }})
	    },
	    routingToMessageDetail(id) {
	      this.$router.push({ name: 'MessageDetail', params: { messageId: id.toString() }})
	    },
	    routingToWishlistDetail(id) {
	      this.$router.push({ name: 'WishlistDetail', params: { wishlistId: id.toString() }})
	    },
	    routingToLocationDetail(id) {
	      this.$router.push({ name: 'LocationDetail', params: { locationId: id.toString() }})
	    },
	    routingToPolicyDetail(id) {
	      this.$router.push({ name: 'PolicyDetail', params: { policyId: id.toString() }})
	    },
	    routingToNotificationDetail(id) {
	      this.$router.push({ name: 'NotificationDetail', params: { notificationId: id.toString() }})
	    },
	    routingToFeedbackDetail(id) {
	      this.$router.push({ name: 'FeedbackDetail', params: { feedbackId: id.toString() }})
	    },
	    routingToHostDetail(id) {
	      this.$router.push({ name: 'HostDetail', params: { hostId: id.toString() }})
	    },
	    routingToGuestDetail(id) {
	      this.$router.push({ name: 'GuestDetail', params: { guestId: id.toString() }})
	    },
	    routingToOccupancyDetail(id) {
	      this.$router.push({ name: 'OccupancyDetail', params: { occupancyId: id.toString() }})
	    },
	    routingToPromotionDetail(id) {
	      this.$router.push({ name: 'PromotionDetail', params: { promotionId: id.toString() }})
	    },
	    routingToAnnouncementDetail(id) {
	      this.$router.push({ name: 'AnnouncementDetail', params: { announcementId: id.toString() }})
	    },
	    routingToDamageReportDetail(id) {
	      this.$router.push({ name: 'DamageReportDetail', params: { damageReportId: id.toString() }})
	    },
	    routingToBanDetail(id) {
	      this.$router.push({ name: 'BanDetail', params: { banId: id.toString() }})
	    },
    
		async handleAddSubmitted() {
	      this.modalFeedbacks = false;
	
	      const currentDate = new Date().getTime();
	      this.feedbackToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.feedbackToAdd);
	      console.log(jsonData);
	      
	      const res = await FeedbackService.addFeedback(jsonData);
	
	      if (res.status === 200) {
	        this.$notify({
	          component: NotificationTemplate,
	          icon: "tim-icons icon-bell-55",
	          type: "success",
	          timeout: 3000,
	        });
	      }
		},
	},
	computed: {
	    columnsBound() {
	      return buildColumnsBound(this.columns, this.sortBy, this.sortOrder);
	    }
	},
	mounted() {
	  	this.initializeColumns();
	    this.renderFeedbacksTable();
	}
};
</script>

<style>
.modal-dialog {
  margin-top: -300px;
}
.ant-table-row  {
	text-align: center;
}
.ant-table-thead th span {
	text-align: center;
	width: 100%
}
.ant-table-fixed td span {
    text-align: center;
}

.table-title {
	font-size: 1.75rem;
	font-weight: bold;
	font-style: italic;
	color: rgb(52, 152, 219); 
	text-align: left;
	padding: 0px 15px;
}

.feedback-link {
	color: #11ba81;
}

</style>
