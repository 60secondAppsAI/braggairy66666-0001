import http from "../http-common"; 

class DamageReportService {
  getAllDamageReports(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/damageReport/damageReports`, searchDTO);
  }
 

  get(damageReportId) {
    return this.getRequest(`/damageReport/${damageReportId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/damageReport?field=${matchData}`, null);
  }

  addDamageReport(data) {
    return http.post("/damageReport/addDamageReport", data);
  }

  update(data) {
  	return http.post("/damageReport/updateDamageReport", data);
  }
  
  uploadImage(data,damageReportId) {
  	return http.postForm("/damageReport/uploadImage/"+damageReportId, data);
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

export default new DamageReportService();
