addSbtPlugin("org.jetbrains.scala" % "sbt-ide-settings" % "1.1.4")
addSbtPlugin("org.scalameta" % "sbt-scalafmt" % "2.6.2")
addSbtPlugin("ch.epfl.scala" % "sbt-scalafix" % "0.14.10")
addSbtPlugin("org.scoverage" % "sbt-scoverage" % "2.4.4")
addSbtPlugin("com.github.sbt" % "sbt-dynver" % "5.2.0")

// Signing for Maven Central (`publishSigned`).
addSbtPlugin("com.github.sbt" % "sbt-pgp" % "2.4.0")

// Benchmarking
addSbtPlugin("com.github.sbt" % "sbt-jmh" % "0.4.9")
addSbtPlugin("com.eed3si9n" % "sbt-assembly" % "2.5.0")
