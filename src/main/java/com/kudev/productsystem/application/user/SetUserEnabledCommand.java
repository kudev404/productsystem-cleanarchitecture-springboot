package com.kudev.productsystem.application.user;

import java.util.UUID;

public record SetUserEnabledCommand(UUID id, boolean enabled) {}