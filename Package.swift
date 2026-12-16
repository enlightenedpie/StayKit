// swift-tools-version: 6.0

import PackageDescription

let package = Package(
    name: "StayKit",
    platforms: [
        .iOS(.v17),
        .macOS(.v14),
    ],
    products: [
        .library(
            name: "StayKitCore",
            targets: ["StayKitCore"]
        ),
    ],
    targets: [
        .target(
            name: "StayKitCore",
            path: "ios/Sources/StayKitCore"
        ),
        .testTarget(
            name: "StayKitCoreTests",
            dependencies: ["StayKitCore"],
            path: "ios/Tests/StayKitCoreTests"
        ),
    ]
)