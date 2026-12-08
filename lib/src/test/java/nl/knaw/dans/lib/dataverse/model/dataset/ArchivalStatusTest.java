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

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ArchivalStatusTest {

    @Test
    public void fromValue_returns_status_for_dataverse_value() {
        assertEquals(ArchivalStatus.PENDING, ArchivalStatus.fromValue("pending"));
        assertEquals(ArchivalStatus.SUCCESS, ArchivalStatus.fromValue("success"));
        assertEquals(ArchivalStatus.FAILURE, ArchivalStatus.fromValue("failure"));
        assertEquals(ArchivalStatus.OBSOLETE, ArchivalStatus.fromValue("obsolete"));
    }

    @Test
    public void fromValue_throws_for_unknown_value() {
        assertThrows(IllegalArgumentException.class, () -> ArchivalStatus.fromValue("SUCCESS"));
    }

    @Test
    public void only_obsolete_is_not_settable() {
        assertTrue(ArchivalStatus.PENDING.isSettable());
        assertTrue(ArchivalStatus.SUCCESS.isSettable());
        assertTrue(ArchivalStatus.FAILURE.isSettable());
        assertFalse(ArchivalStatus.OBSOLETE.isSettable());
    }
}
