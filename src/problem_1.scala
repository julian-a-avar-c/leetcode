/*
 * Given an array of integers nums and an integer target, return indices of the two numbers such that they add up to target.
 * You may assume that each input would have exactly one solution, and you may not use the same element twice.
 * You can return the answer in any order.
 */
package leetcode.problem_1

import util.boundary, boundary.break

object Solution {
  def twoSum(nums: Array[Int], target: Int): Array[Int] = {
    import collection.mutable.Map
    val map = Map.empty[Int, Int]

    boundary {
      for (n, i) <- nums.zipWithIndex do //
        if map contains n
        then break { Array(map(n), i) }
        else map.update(target - n, i)
      null
    }
  }
}

case class Example(
    input: (nums: Array[Int], target: Int),
    output: Array[Int]
)

val examples = Seq(
  Example(
    input = (nums = Array(2, 7, 11, 15), target = 9),
    output = Array(0, 1)
  ),
  Example(
    input = (nums = Array(3, 2, 4), target = 6),
    output = Array(1, 2)
  ),
  Example(
    input = (nums = Array(3, 3), target = 9),
    output = Array(0, 1)
  )
)
