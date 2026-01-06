name := "scamandrill"

organization := "io.github.scamandrill"

lazy val root = project.in(file("."))

licenses += ("Apache-2.0", url("https://spdx.org/licenses/Apache-2.0"))

description := "Scala client for Mandrill api"

scalaVersion := "2.13.17"

crossScalaVersions := Seq("2.13.17")

scalacOptions := Seq(
  "-feature", "-unchecked", "-deprecation", "-encoding", "utf8"
)

Test / parallelExecution := true

libraryDependencies ++= {
  Seq(
    "org.playframework" %% "play-ahc-ws-standalone"       % "3.0.9",
    "org.playframework" %% "play-ws-standalone-json"      % "3.0.9",
    "joda-time"         % "joda-time"                     % "2.12.7",
    "org.slf4j"         % "slf4j-api"                     % "2.0.17"
  ) ++ Seq(
    "org.scalatest"            %%  "scalatest"       % "3.2.19"   % "test",
    "org.playframework"        %%  "play-test"       % "3.0.10"   % "test",
    "org.slf4j"                %   "slf4j-simple"    % "2.0.17"  % "test"
  )
}

githubOwner := "paperculture"

githubRepository := "scamandrill"

githubTokenSource := TokenSource.GitConfig("github.token")

Test / publishArtifact := false

publishMavenStyle := true

pomIncludeRepository := { _ => false }

pomExtra :=
  <url>http://github.com/scamandrill/scamandrill</url>
    <scm>
      <connection>scm:git:github.com/scamandrill/scamandrill.git</connection>
      <developerConnection>scm:git:git@github.com:scamandrill/scamandrill.git</developerConnection>
      <url>github.com/scamandrill/scamandrill</url>
    </scm>
    <developers>
      <developer>
        <id>dzsessona</id>
        <name>Diego Zambelli Sessona</name>
        <url>https://www.linkedin.com/in/diegozambellisessona</url>
      </developer>
      <developer>
        <id>graingert</id>
        <name>Thomas Grainger</name>
        <url>https://graingert.co.uk/</url>
      </developer>
    </developers>

publishTo := githubPublishTo.value

publishConfiguration := publishConfiguration.value.withOverwrite(true)

publishLocalConfiguration := publishLocalConfiguration.value.withOverwrite(true)
