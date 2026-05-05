package com.re.bai3.exception;

import java.util.Map;

public record ApiError(String message, Map<String, String> fieldErrors) {}
