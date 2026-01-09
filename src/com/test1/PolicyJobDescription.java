package com.test1;

public class PolicyJobDescription {
	private long jobId;
	private String jobCode;
	private String jobTitle;
	private String jobFamily;
	private String jobLevel;
	private String department;
	private String locationType;
	private String employmentType;
	private String reportingManagerRole;
	private String keyResponsibilities;
	private String requiredSkills;
	private long minimumExperienceYears;
	private String educationRequirement;

	public PolicyJobDescription() {

	}

	public PolicyJobDescription(long jobId, String jobCode, String jobTitle, String jobFamily, String jobLevel,
			String department, String locationType, String employmentType, String reportingManagerRole,
			String keyResponsibilities, String requiredSkills, long minimumExperienceYears,
			String educationRequirement) {
		super();
		this.jobId = jobId;
		this.jobCode = jobCode;
		this.jobTitle = jobTitle;
		this.jobFamily = jobFamily;
		this.jobLevel = jobLevel;
		this.department = department;
		this.locationType = locationType;
		this.employmentType = employmentType;
		this.reportingManagerRole = reportingManagerRole;
		this.keyResponsibilities = keyResponsibilities;
		this.requiredSkills = requiredSkills;
		this.minimumExperienceYears = minimumExperienceYears;
		this.educationRequirement = educationRequirement;
	}

	public long getJobId() {
		return jobId;
	}

	public void setJobId(long jobId) {
		this.jobId = jobId;
	}

	public String getJobCode() {
		return jobCode;
	}

	public void setJobCode(String jobCode) {
		this.jobCode = jobCode;
	}

	public String getJobTitle() {
		return jobTitle;
	}

	public void setJobTitle(String jobTitle) {
		this.jobTitle = jobTitle;
	}

	public String getJobFamily() {
		return jobFamily;
	}

	public void setJobFamily(String jobFamily) {
		this.jobFamily = jobFamily;
	}

	public String getJobLevel() {
		return jobLevel;
	}

	public void setJobLevel(String jobLevel) {
		this.jobLevel = jobLevel;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public String getLocationType() {
		return locationType;
	}

	public void setLocationType(String locationType) {
		this.locationType = locationType;
	}

	public String getEmploymentType() {
		return employmentType;
	}

	public void setEmploymentType(String employmentType) {
		this.employmentType = employmentType;
	}

	public String getReportingManagerRole() {
		return reportingManagerRole;
	}

	public void setReportingManagerRole(String reportingManagerRole) {
		this.reportingManagerRole = reportingManagerRole;
	}

	public String getKeyResponsibilities() {
		return keyResponsibilities;
	}

	public void setKeyResponsibilities(String keyResponsibilities) {
		this.keyResponsibilities = keyResponsibilities;
	}

	public String getRequiredSkills() {
		return requiredSkills;
	}

	public void setRequiredSkills(String requiredSkills) {
		this.requiredSkills = requiredSkills;
	}

	public long getMinimumExperienceYears() {
		return minimumExperienceYears;
	}

	public void setMinimumExperienceYears(long minimumExperienceYears) {
		this.minimumExperienceYears = minimumExperienceYears;
	}

	public String getEducationRequirement() {
		return educationRequirement;
	}

	public void setEducationRequirement(String educationRequirement) {
		this.educationRequirement = educationRequirement;
	}

}
