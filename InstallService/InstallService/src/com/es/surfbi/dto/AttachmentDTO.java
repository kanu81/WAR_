package com.es.surfbi.dto;

public class AttachmentDTO {
	 public String fileName;
	    public String fileURL;
	    public String id;
	    public String fileCreationDate;
	    public String originalFileName;
	    public String getOriginalFileName() {
			return originalFileName;
		}

		public void setOriginalFileName(String originalFileName) {
			this.originalFileName = originalFileName;
		}

		public String getFileName() {
	        return fileName;
	    }

	    public void setFileName(String fileName) {
	        this.fileName = fileName;
	    }

	   public String getId() {
			return id;
		}

		public void setId(String id) {
			this.id = id;
		}

		public String getFileURL() {
			return fileURL;
		}

		public void setFileURL(String fileURL) {
			this.fileURL = fileURL;
		}

		public String getFileCreationDate() {
			return fileCreationDate;
		}

		public void setFileCreationDate(String fileCreationDate) {
			this.fileCreationDate = fileCreationDate;
		}

		
}
