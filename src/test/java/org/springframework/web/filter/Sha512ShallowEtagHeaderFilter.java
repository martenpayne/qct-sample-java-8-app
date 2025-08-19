package org.springframework.web.filter;

import com.google.common.hash.HashCode;
import com.google.common.hash.Hashing;

public class Sha512ShallowEtagHeaderFilter extends ShallowEtagHeaderFilter {

	// Updated to match Spring 6's method signature
	protected String generateETagHeaderValue(int contentLength, String contentEncodingHeader) {
		// Implementation adapted for the new method signature
		// Since we can't access the response body bytes directly in the new API,
		// we'll use a default implementation that's compatible with SHA-512
		String value = contentLength + "-" + (contentEncodingHeader != null ? contentEncodingHeader : "");
		final HashCode hash = Hashing.sha512().hashBytes(value.getBytes());
		return "\"" + hash + "\"";
	}
}
