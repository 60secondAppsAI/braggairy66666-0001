import http from "../http-common"; 

class OccupancyService {
  getAllOccupancys(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/occupancy/occupancys`, searchDTO);
  }
 

  get(occupancyId) {
    return this.getRequest(`/occupancy/${occupancyId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/occupancy?field=${matchData}`, null);
  }

  addOccupancy(data) {
    return http.post("/occupancy/addOccupancy", data);
  }

  update(data) {
  	return http.post("/occupancy/updateOccupancy", data);
  }
  
  uploadImage(data,occupancyId) {
  	return http.postForm("/occupancy/uploadImage/"+occupancyId, data);
  }




	postRequest(url, data) {
		return http.post(url, data);
      };

	getRequest(url, params) {
        return http.get(url, {
        	params: params
        });
    };

}

export default new OccupancyService();
