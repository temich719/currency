plugins {
    kotlin("jvm")
    id("com.google.protobuf") version "0.9.4"
}

dependencies {
    implementation(kotlin("stdlib"))

    implementation("net.devh:grpc-server-spring-boot-starter:3.1.0.RELEASE")

    implementation("io.grpc:grpc-services:1.65.1")
    implementation("io.grpc:grpc-protobuf:1.65.1")
    implementation("com.google.protobuf:protobuf-java-util:4.27.2")

    implementation("io.grpc:grpc-kotlin-stub:1.4.1")
    implementation("com.google.protobuf:protobuf-kotlin:4.27.2")

    runtimeOnly("io.grpc:grpc-netty-shaded:1.65.1")

    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.8.1")
}

protobuf {
    protoc {
        artifact = "com.google.protobuf:protoc:4.27.2"
    }
    plugins {
        create("grpc") {
            artifact = "io.grpc:protoc-gen-grpc-java:1.65.1"
        }
        create("grpckt") {
            artifact = "io.grpc:protoc-gen-grpc-kotlin:1.4.1:jdk8@jar"
        }
    }
    generateProtoTasks {
        all().forEach { task ->
            task.plugins {
                create("grpc")
                create("grpckt")
            }
        }
    }
}

