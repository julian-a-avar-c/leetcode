package leetcode

trait Showable:
  type Self
  extension (self: Self) def show: String

object Showable {
  given Unit is Showable:
    extension (self: Unit) def show = "unit"

  given Int is Showable:
    extension (self: Self) def show = self.toString

  given [T: Showable] => Array[T] is Showable:
    extension (self: Array[T])
      def show = self.map(_.show).mkString("[", ",", "]")
}

@main
def main(index: Int) = {
  import Showable.given

  val result = index match
    case 1 =>
      import problem_1.*
      Solution.twoSum(examples(0).input.nums, examples(0).input.target).show
    case _ =>
      ().show
  end result

  println(result)
}
