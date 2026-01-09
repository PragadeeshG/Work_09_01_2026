package com.test1;

public class PolicyJobDescriptionAlignment {
	private long alignmentId;
	private long jobId;
	private String businessUnit;
	private String alignedRoleUnit;
	private String competencyFramework;
	private String performanceLevel;
	private String salaryBandCode;
	private String careerPathMapping;
	private String internalBenchmarkScore;
	private String externalMarketScore;
	private String alignmentReviewedBy;
	private String alignmentReviewedString;
	private String approvalStatus;
	private String approvedBy;

	public PolicyJobDescriptionAlignment() {

	}

	public PolicyJobDescriptionAlignment(long alignmentId, long jobId, String businessUnit, String alignedRoleUnit,
			String competencyFramework, String performanceLevel, String salaryBandCode, String careerPathMapping,
			String internalBenchmarkScore, String externalMarketScore, String alignmentReviewedBy,
			String alignmentReviewedString, String approvalStatus, String approvedBy) {
		super();
		this.alignmentId = alignmentId;
		this.jobId = jobId;
		this.businessUnit = businessUnit;
		this.alignedRoleUnit = alignedRoleUnit;
		this.competencyFramework = competencyFramework;
		this.performanceLevel = performanceLevel;
		this.salaryBandCode = salaryBandCode;
		this.careerPathMapping = careerPathMapping;
		this.internalBenchmarkScore = internalBenchmarkScore;
		this.externalMarketScore = externalMarketScore;
		this.alignmentReviewedBy = alignmentReviewedBy;
		this.alignmentReviewedString = alignmentReviewedString;
		this.approvalStatus = approvalStatus;
		this.approvedBy = approvedBy;
	}

	public long getAlignmentId() {
		return alignmentId;
	}

	public void setAlignmentId(long alignmentId) {
		this.alignmentId = alignmentId;
	}

	public long getJobId() {
		return jobId;
	}

	public void setJobId(long jobId) {
		this.jobId = jobId;
	}

	public String getBusinessUnit() {
		return businessUnit;
	}

	public void setBusinessUnit(String businessUnit) {
		this.businessUnit = businessUnit;
	}

	public String getAlignedRoleUnit() {
		return alignedRoleUnit;
	}

	public void setAlignedRoleUnit(String alignedRoleUnit) {
		this.alignedRoleUnit = alignedRoleUnit;
	}

	public String getCompetencyFramework() {
		return competencyFramework;
	}

	public void setCompetencyFramework(String competencyFramework) {
		this.competencyFramework = competencyFramework;
	}

	public String getPerformanceLevel() {
		return performanceLevel;
	}

	public void setPerformanceLevel(String performanceLevel) {
		this.performanceLevel = performanceLevel;
	}

	public String getSalaryBandCode() {
		return salaryBandCode;
	}

	public void setSalaryBandCode(String salaryBandCode) {
		this.salaryBandCode = salaryBandCode;
	}

	public String getCareerPathMapping() {
		return careerPathMapping;
	}

	public void setCareerPathMapping(String careerPathMapping) {
		this.careerPathMapping = careerPathMapping;
	}

	public String getInternalBenchmarkScore() {
		return internalBenchmarkScore;
	}

	public void setInternalBenchmarkScore(String internalBenchmarkScore) {
		this.internalBenchmarkScore = internalBenchmarkScore;
	}

	public String getExternalMarketScore() {
		return externalMarketScore;
	}

	public void setExternalMarketScore(String externalMarketScore) {
		this.externalMarketScore = externalMarketScore;
	}

	public String getAlignmentReviewedBy() {
		return alignmentReviewedBy;
	}

	public void setAlignmentReviewedBy(String alignmentReviewedBy) {
		this.alignmentReviewedBy = alignmentReviewedBy;
	}

	public String getAlignmentReviewedString() {
		return alignmentReviewedString;
	}

	public void setAlignmentReviewedString(String alignmentReviewedString) {
		this.alignmentReviewedString = alignmentReviewedString;
	}

	public String getApprovalStatus() {
		return approvalStatus;
	}

	public void setApprovalStatus(String approvalStatus) {
		this.approvalStatus = approvalStatus;
	}

	public String getApprovedBy() {
		return approvedBy;
	}

	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}

}
