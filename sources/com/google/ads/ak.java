package com.google.ads;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import com.google.ads.an;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
/* loaded from: classes.dex */
public class ak extends aj {
    private static Method d = null;
    private static Method e = null;
    private static Method f = null;
    private static Method g = null;
    private static Method h = null;
    private static String i = null;
    private static long j = 0;
    static boolean c = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a extends Exception {
        public a() {
        }

        public a(Throwable th) {
            super(th);
        }
    }

    public static ak a(String str, Context context) {
        b(str, context);
        return new ak(context);
    }

    protected static synchronized void b(String str, Context context) {
        synchronized (ak.class) {
            if (!c) {
                try {
                    i = str;
                    f(context);
                    j = b().longValue();
                    c = true;
                } catch (a e2) {
                } catch (UnsupportedOperationException e3) {
                }
            }
        }
    }

    protected ak(Context context) {
        super(context);
    }

    @Override // com.google.ads.aj
    protected void b(Context context) {
        try {
            try {
                a(1, c());
            } catch (a e2) {
            }
            try {
                a(2, a());
            } catch (a e3) {
            }
            try {
                a(25, b().longValue());
            } catch (a e4) {
            }
            try {
                a(24, d(context));
            } catch (a e5) {
            }
        } catch (IOException e6) {
        }
    }

    @Override // com.google.ads.aj
    protected void c(Context context) {
        try {
            try {
                a(2, a());
            } catch (a e2) {
            }
            try {
                a(1, c());
            } catch (a e3) {
            }
            try {
                long longValue = b().longValue();
                a(25, longValue);
                if (j != 0) {
                    a(17, longValue - j);
                    a(23, j);
                }
            } catch (a e4) {
            }
            try {
                ArrayList<Long> a2 = a(this.a, this.b);
                a(14, a2.get(0).longValue());
                a(15, a2.get(1).longValue());
                if (a2.size() >= 3) {
                    a(16, a2.get(2).longValue());
                }
            } catch (a e5) {
            }
            try {
                a(27, e(context));
            } catch (a e6) {
            }
        } catch (IOException e7) {
        }
    }

    static String a() throws a {
        if (i == null) {
            throw new a();
        }
        return i;
    }

    static Long b() throws a {
        if (d == null) {
            throw new a();
        }
        try {
            return (Long) d.invoke(null, new Object[0]);
        } catch (IllegalAccessException e2) {
            throw new a(e2);
        } catch (InvocationTargetException e3) {
            throw new a(e3);
        }
    }

    static String d(Context context) throws a {
        if (h == null) {
            throw new a();
        }
        try {
            String str = (String) h.invoke(null, context);
            if (str == null) {
                throw new a();
            }
            return str;
        } catch (IllegalAccessException e2) {
            throw new a(e2);
        } catch (InvocationTargetException e3) {
            throw new a(e3);
        }
    }

    static String c() throws a {
        if (e == null) {
            throw new a();
        }
        try {
            return (String) e.invoke(null, new Object[0]);
        } catch (IllegalAccessException e2) {
            throw new a(e2);
        } catch (InvocationTargetException e3) {
            throw new a(e3);
        }
    }

    static ArrayList<Long> a(MotionEvent motionEvent, DisplayMetrics displayMetrics) throws a {
        if (g == null || motionEvent == null) {
            throw new a();
        }
        try {
            return (ArrayList) g.invoke(null, motionEvent, displayMetrics);
        } catch (IllegalAccessException e2) {
            throw new a(e2);
        } catch (InvocationTargetException e3) {
            throw new a(e3);
        }
    }

    static String e(Context context) throws a {
        if (f == null) {
            throw new a();
        }
        try {
            ByteBuffer byteBuffer = (ByteBuffer) f.invoke(null, context);
            if (byteBuffer == null) {
                throw new a();
            }
            return aq.a(byteBuffer.array(), false);
        } catch (IllegalAccessException e2) {
            throw new a(e2);
        } catch (InvocationTargetException e3) {
            throw new a(e3);
        }
    }

    private static String b(byte[] bArr, String str) throws a {
        try {
            return new String(an.a(bArr, str), "UTF-8");
        } catch (an.a e2) {
            throw new a(e2);
        } catch (ap e3) {
            throw new a(e3);
        } catch (UnsupportedEncodingException e4) {
            throw new a(e4);
        }
    }

    private static void f(Context context) throws a {
        try {
            byte[] a2 = an.a(ao.a());
            byte[] a3 = an.a(a2, ao.b());
            File cacheDir = context.getCacheDir();
            if (cacheDir == null && (cacheDir = context.getDir("dex", 0)) == null) {
                throw new a();
            }
            File createTempFile = File.createTempFile("ads", ".jar", cacheDir);
            FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
            fileOutputStream.write(a3, 0, a3.length);
            fileOutputStream.close();
            DexClassLoader dexClassLoader = new DexClassLoader(createTempFile.getAbsolutePath(), cacheDir.getAbsolutePath(), null, context.getClassLoader());
            Class loadClass = dexClassLoader.loadClass(b(a2, ao.c()));
            Class loadClass2 = dexClassLoader.loadClass(b(a2, ao.i()));
            Class loadClass3 = dexClassLoader.loadClass(b(a2, ao.g()));
            Class loadClass4 = dexClassLoader.loadClass(b(a2, ao.k()));
            Class loadClass5 = dexClassLoader.loadClass(b(a2, ao.e()));
            d = loadClass.getMethod(b(a2, ao.d()), new Class[0]);
            e = loadClass2.getMethod(b(a2, ao.j()), new Class[0]);
            f = loadClass3.getMethod(b(a2, ao.h()), Context.class);
            g = loadClass4.getMethod(b(a2, ao.l()), MotionEvent.class, DisplayMetrics.class);
            h = loadClass5.getMethod(b(a2, ao.f()), Context.class);
            String name = createTempFile.getName();
            createTempFile.delete();
            new File(cacheDir, name.replace(".jar", ".dex")).delete();
        } catch (an.a e2) {
            throw new a(e2);
        } catch (ap e3) {
            throw new a(e3);
        } catch (FileNotFoundException e4) {
            throw new a(e4);
        } catch (IOException e5) {
            throw new a(e5);
        } catch (ClassNotFoundException e6) {
            throw new a(e6);
        } catch (NoSuchMethodException e7) {
            throw new a(e7);
        } catch (NullPointerException e8) {
            throw new a(e8);
        }
    }
}
