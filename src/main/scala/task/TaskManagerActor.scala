package task

import org.apache.pekko.actor.typed.Behavior
import org.apache.pekko.actor.typed.scaladsl.Behaviors

import java.util.UUID

object TaskManagerActor {

  def apply(): Behavior[TaskCommand] = {
    apply(Map.empty)
  }


  private def apply(state: Map[UUID, Task]): Behavior[TaskCommand] = Behaviors.receive { (context, message) =>
    message match {
      case AddTask(id, name) =>
        val newTask = Task(id, name)
        val updatedState = state + (id -> newTask)
        apply(updatedState)
      case DeleteTask(id) =>
        val updatedState = state - id
        apply(updatedState)
      case GetCount(replyTo) =>
        val count = state.size
        replyTo ! count
        Behaviors.same
      case GetAll(replyTo) =>
        val allTasks = state.values.toList
        replyTo ! allTasks
        Behaviors.same
    }
  }

}
