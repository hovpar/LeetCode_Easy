package p812_largest_triangle_area;

class SolutionVariants {

    interface Solver {
        double largestTriangleArea(int[][] points);
    }

    //Fails on LeetCode
    //Heron's formula requires calculating three distances using square roots, followed by another square root for the area.
    static class HeronsFormulaSolver implements Solver {
        @Override
        public double largestTriangleArea(int[][] points) {
            double maxArea = 0.0;
            int numberOfPoints = points.length;

            for (int i = 0; i < numberOfPoints; i++) {
                for (int j = i + 1; j < numberOfPoints; j++) {
                    for (int k = j + 1; k < numberOfPoints; k++) {
                        double sideA = distance(points[i], points[j]);
                        double sideB = distance(points[j], points[k]);
                        double sideC = distance(points[i], points[k]);

                        double semiPerimeter = (sideA + sideB + sideC) / 2.0;

                        double area = Math.sqrt(
                                semiPerimeter * (semiPerimeter - sideA) * (semiPerimeter - sideB)
                                        * (semiPerimeter - sideC));

                        maxArea = Math.max(maxArea, area);
                    }
                }
            }

            return maxArea;
        }

        private double distance(int[] point1, int[] point2) {
            double dx = point1[0] - point2[0];
            double dy = point1[1] - point2[1];

            return Math.hypot(dx, dy);
        }
    }

    static class CrossProductSolver implements Solver {
        @Override
        public double largestTriangleArea(int[][] points) {
            double maxArea = 0.0;
            int numberOfPoints = points.length;

            for (int i = 0; i < numberOfPoints; i++) {
                for (int j = i + 1; j < numberOfPoints; j++) {
                    for (int k = j + 1; k < numberOfPoints; k++) {
                        double area = triangleArea(points[i], points[j], points[k]);

                        maxArea = Math.max(maxArea, area);
                    }
                }
            }

            return maxArea;
        }

        private double triangleArea(int[] p1, int[] p2, int[] p3) {
            return Math.abs((p2[0] - p1[0]) * (p3[1] - p1[1]) - (p2[1] - p1[1]) * (p3[0] - p1[0])) / 2.0;
        }
    }

}
