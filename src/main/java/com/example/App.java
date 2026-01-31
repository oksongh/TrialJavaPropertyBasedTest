package com.example;

/**
 * Hello world!
 *
 */
@FunctionalInterface
interface TriFunction {
    String apply(boolean a, boolean b, boolean c);
}

public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        App.all(App::fooExpected, App::fooBlock);

    }

    public static boolean all(TriFunction f, TriFunction f2) {
        boolean[] values = { false, true };

        for (boolean a : values) {
            for (boolean b : values) {
                for (boolean c : values) {
                    if (!f.apply(a, b, c).equals(f2.apply(a, b, c))) {
                        // IO.println("" + a + "," + b + "," + c);
                        return false;
                    }

                }
            }
        }
        return true;
    }

    public static String fooExpected(boolean flag, boolean flag2, boolean flag3) {
        String str = "baz";

        if (flag) {
            str = "foo";
        }
        if (flag2) {
            str = "bar";
        } else if (flag3) {
            str = "qux";
        }
        return str;
    }

    public static String fooBlock(boolean flag, boolean flag2, boolean flag3) {
        final String str;
        {
            String tmpstr = "baz";
            if (flag) {
                tmpstr = "foo";
            }
            if (flag2) {
                tmpstr = "bar";
            } else if (flag3) {
                tmpstr = "qux";
            }
            str = tmpstr;
        }
        return str;
    }

    public static String fooCond(boolean flag, boolean flag2, boolean flag3) {
        String str;

        if (flag) {
            str = "foo";
        } else {
            str = "baz";
        }
        if (flag2) {
            str = "bar";
        } else if (flag3) {
            str = "qux";
        }
        return str;
    }

    public static String fooCond2(boolean flag, boolean flag2, boolean flag3) {
        final String str;

        if (flag2) {
            str = "bar";
        } else if (flag3) {
            str = "qux";
        } else if (flag) {
            str = "foo";
        } else {
            str = "baz";
        }
        return str;
    }

    public static String fooCond3(boolean flag, boolean flag2, boolean flag3) {
        String str = "baz";

        if (flag) {
            str = "foo";
        } else {
            if (flag2) {
                str = "bar";
            } else if (flag3) {
                str = "qux";
            }
        }
        return str;
    }

    public static String fooSwitch(boolean flag, boolean flag2, boolean flag3) {
        String str = switch (new Tuple3(flag, flag2, flag3)) {
            case Tuple3(_, var f2, _) when f2 -> "bar";
            case Tuple3(_, var f2, var f3) when !f2 && f3 -> "qux";
            case Tuple3(var f, var f2, var f3) when f && !f2 && !f3 -> "foo";
            default -> "baz";
        };
        return str;
    }

    static record Tuple3(boolean f, boolean f2, boolean f3) {
    }

}
