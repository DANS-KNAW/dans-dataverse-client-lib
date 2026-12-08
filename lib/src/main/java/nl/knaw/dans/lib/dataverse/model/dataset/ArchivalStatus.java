/*
 * Copyright (C) 2021 DANS - Data Archiving and Networked Services (info@dans.knaw.nl)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package nl.knaw.dans.lib.dataverse.model.dataset;

import java.util.Arrays;

/**
 * The values of the "status" field in the archival status of a dataset version.
 *
 * @see DatasetArchivalStatus
 */
public enum ArchivalStatus {
    /**
     * Archiving has started but is not finished yet.
     */
    PENDING("pending"),
    /**
     * The version was archived successfully; the message is the location (URL) of the archival copy.
     */
    SUCCESS("success"),
    /**
     * Archiving failed; the message describes the failure.
     */
    FAILURE("failure"),
    /**
     * The version was archived, but its metadata was updated afterwards, so that the archival copy is out of date. Dataverse sets this status itself;
     * it cannot be set through the API.
     */
    OBSOLETE("obsolete");

    private final String value;

    ArchivalStatus(String value) {
        this.value = value;
    }

    /**
     * @return the value as used by Dataverse
     */
    public String getValue() {
        return value;
    }

    /**
     * @return whether this status can be set through the API
     */
    public boolean isSettable() {
        return this != OBSOLETE;
    }

    /**
     * Returns the status with the given value, as used by Dataverse.
     *
     * @param value the value, e.g. "success"
     * @return the status
     * @throws IllegalArgumentException if there is no status with this value
     */
    public static ArchivalStatus fromValue(String value) {
        return Arrays.stream(values())
            .filter(s -> s.value.equals(value))
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("Unknown archival status: " + value));
    }
}
