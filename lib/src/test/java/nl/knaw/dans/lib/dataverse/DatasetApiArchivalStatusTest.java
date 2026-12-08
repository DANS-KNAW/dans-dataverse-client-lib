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
package nl.knaw.dans.lib.dataverse;

import nl.knaw.dans.lib.dataverse.model.DataMessage;
import nl.knaw.dans.lib.dataverse.model.dataset.ArchivalStatus;
import nl.knaw.dans.lib.dataverse.model.dataset.DatasetArchivalStatus;
import org.junit.jupiter.api.Test;

import java.nio.file.Paths;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static org.mockito.ArgumentMatchers.anyMap;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class DatasetApiArchivalStatusTest {
    private static final Map<String, List<String>> PID_PARAMS = Map.of("persistentId", Collections.singletonList("doi:10.5072/FK2/ABC"));

    private final HttpClientWrapper wrapper = mock(HttpClientWrapper.class);

    @Test
    void getArchivalStatus_by_pid_uses_persistentId_path_and_parameter() throws Exception {
        new DatasetApi(wrapper, "doi:10.5072/FK2/ABC", true, null).getArchivalStatus("1.0");

        verify(wrapper).get(eq(Paths.get("api/datasets/:persistentId/1.0/archivalStatus")), eq(PID_PARAMS), anyMap(),
            eq(DatasetArchivalStatus.class));
    }

    @Test
    void getArchivalStatus_by_database_id_uses_id_in_path() throws Exception {
        new DatasetApi(wrapper, "2", false, null).getArchivalStatus(":latest");

        verify(wrapper).get(eq(Paths.get("api/datasets/2/:latest/archivalStatus")), eq(Collections.emptyMap()), anyMap(),
            eq(DatasetArchivalStatus.class));
    }

    @Test
    void setArchivalStatus_by_database_id_uses_id_in_path() throws Exception {
        var json = "{\"status\":\"success\",\"message\":\"https://archive.example/bag\"}";
        when(wrapper.writeValueAsString(new DatasetArchivalStatus("success", "https://archive.example/bag"))).thenReturn(json);

        new DatasetApi(wrapper, "2", false, null).setArchivalStatus("1.0", ArchivalStatus.SUCCESS, "https://archive.example/bag");

        verify(wrapper).putJsonString(eq(Paths.get("api/datasets/2/1.0/archivalStatus")), eq(json), eq(Collections.emptyMap()), anyMap(),
            eq(DataMessage.class));
    }

    @Test
    void deleteArchivalStatus_by_database_id_uses_id_in_path() throws Exception {
        new DatasetApi(wrapper, "2", false, null).deleteArchivalStatus("1.0");

        verify(wrapper).delete(eq(Paths.get("api/datasets/2/1.0/archivalStatus")), eq(Collections.emptyMap()), eq(DataMessage.class));
    }
}
