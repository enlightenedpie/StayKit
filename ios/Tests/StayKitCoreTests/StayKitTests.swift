import StayKitCore
import Testing

@Suite("StayKit")
struct StayKitTests {
  @Test("version is set")
  func versionIsSet() {
    #expect(StayKit.version == "0.1.0")
  }
}
