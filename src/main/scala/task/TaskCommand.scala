package task

import org.apache.pekko.actor.typed.ActorRef

import java.util.UUID

final case class Task(id: UUID, name:String)

sealed trait TaskCommand
final case class AddTask(id:UUID, name:String) extends TaskCommand
final case class DeleteTask(id:UUID) extends TaskCommand
final case class GetCount(replyTo: ActorRef[Int]) extends TaskCommand
final case class GetAll(replyTo:ActorRef[List[Task]]) extends TaskCommand
