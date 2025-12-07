package task

import org.apache.pekko.actor.typed.{ActorSystem, ActorRef}
import org.apache.pekko.actor.typed.scaladsl.AskPattern._
import org.apache.pekko.util.Timeout

import scala.concurrent.duration._
import scala.concurrent.ExecutionContextExecutor
import java.util.UUID

object Main {

  def main(args: Array[String]): Unit = {

    implicit val system: ActorSystem[TaskCommand] =
      ActorSystem(TaskManagerActor(), "taskManager")

    implicit val timeout: Timeout = 3.seconds
    implicit val ec: ExecutionContextExecutor = system.executionContext

    val actor: ActorRef[TaskCommand] = system

    // Fire-and-forget commands
    val id1 = UUID.randomUUID()
    val id2 = UUID.randomUUID()

    actor ! AddTask(id1, "Learn Pekko")
    actor ! AddTask(id2, "Build Actor System")
    actor ! DeleteTask(id1)

    // ASK for count
    val countF = actor.ask(ref => GetCount(ref))
    countF.foreach(count => println(s"Task Count: $count"))

    // ASK for all tasks
    val allF = actor.ask(ref => GetAll(ref))
    allF.foreach(tasks => println(s"All Tasks: $tasks"))
  }
}
