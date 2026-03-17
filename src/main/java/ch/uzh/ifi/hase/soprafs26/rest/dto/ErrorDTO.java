package ch.uzh.ifi.hase.soprafs26.rest.dto;

/**
 * Error DTO for standardized error response format
 */
public class ErrorDTO {
	private String reason;

	public ErrorDTO() {
	}

	public ErrorDTO(String reason) {
		this.reason = reason;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}
}
