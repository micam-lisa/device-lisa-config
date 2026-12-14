# device-lisa-config

Device-specific configuration for Xiaomi 11 Lite 5G NE (`lisa`, SM7325).

Single-responsibility module `org.micam.lisa.config:lisaconfig`:

- Sensor inventory (GW3 wide 64 MP, IMX355 ultrawide 8 MP, S5K5E9 telemacro
  5 MP, S5K3T2 front 20 MP) and lens-role classification from Camera2
  characteristics (focal length + minimum focus distance + resolution).
- Expected-hardware flags that encode documented limitations as data
  (e.g. no OIS actuator, SuperEIS not publicly selectable) — the runtime
  probe in `camera-core` remains authoritative.
- Recommended resolution/fps defaults and the AOSP `device.mk` integration
  reference.

Build standalone:

```bash
./gradlew :lisaconfig:assembleRelease
```

Consumed by [`camera-ui`](https://github.com/micam-lisa/camera-ui) via Gradle
composite build (`includeBuild("../device-lisa-config")`). See the
[dependency map](https://github.com/micam-lisa/docs).

## License

Apache-2.0.
