import http from "../http-common"; 

class BanService {
  getAllBans(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/ban/bans`, searchDTO);
  }
 

  get(banId) {
    return this.getRequest(`/ban/${banId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/ban?field=${matchData}`, null);
  }

  addBan(data) {
    return http.post("/ban/addBan", data);
  }

  update(data) {
  	return http.post("/ban/updateBan", data);
  }
  
  uploadImage(data,banId) {
  	return http.postForm("/ban/uploadImage/"+banId, data);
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

export default new BanService();
