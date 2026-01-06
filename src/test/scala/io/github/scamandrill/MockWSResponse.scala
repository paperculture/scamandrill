package io.github.scamandrill

import java.net.URI
import org.apache.pekko.stream.scaladsl.Source
import org.apache.pekko.util.ByteString
import play.api.libs.ws.{StandaloneWSResponse, WSCookie}

case class MockWSResponse(
  bytes: Option[ByteString],
  status: Int,
  headers: Map[String, Seq[String]],
  statusText: String,
  cookies: Seq[WSCookie],
  uri: URI
) extends StandaloneWSResponse {
  override def underlying[T]: T = ???

  override def cookie(name: String): Option[WSCookie] = cookies.find(_.name == name)

  override def body: String = bytes.map(_.utf8String).getOrElse("")

  override def bodyAsBytes: ByteString = bytes.getOrElse(ByteString())

  override def bodyAsSource: Source[ByteString, _] = Source.single(bodyAsBytes)
}