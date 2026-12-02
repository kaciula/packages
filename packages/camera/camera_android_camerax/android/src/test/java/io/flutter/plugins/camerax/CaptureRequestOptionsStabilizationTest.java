// Copyright 2013 The Flutter Authors
// Use of this source code is governed by a BSD-style license that can be
// found in the LICENSE file.

package io.flutter.plugins.camerax;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureRequest.Key;
import androidx.camera.camera2.interop.CaptureRequestOptions;
import java.util.Map;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;

// Runs on Robolectric so that the CaptureRequest key constants are real.
@RunWith(RobolectricTestRunner.class)
public class CaptureRequestOptionsStabilizationTest {
  @SuppressWarnings("unchecked")
  @Test
  public void pigeon_defaultConstructor_convertsOpticalStabilizationModeToInt() {
    final CaptureRequestOptions.Builder mockBuilder = mock(CaptureRequestOptions.Builder.class);
    when(mockBuilder.build()).thenReturn(mock(CaptureRequestOptions.class));
    final PigeonApiCaptureRequestOptions api =
        new CaptureRequestOptionsProxyApi(mock(ProxyApiRegistrar.class)) {
          @Override
          CaptureRequestOptions.Builder createBuilder() {
            return mockBuilder;
          }
        };

    final Map<CaptureRequest.Key<?>, Object> options =
        Map.of(CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE, 1L);
    api.pigeon_defaultConstructor(options);

    verify(mockBuilder)
        .setCaptureRequestOption(
            (Key<Object>) (Key<?>) CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE, 1);
  }
}
