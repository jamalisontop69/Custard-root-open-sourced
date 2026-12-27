package com.goingpara.app;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class RootShell {
    private static final int MAX_OUTPUT = 524288;

    public static final class Result {
        public final int code;
        public final String out;
        public final boolean timedOut;

        public Result(int i2, String str, boolean z2) {
            this.code = i2;
            this.out = str;
            this.timedOut = z2;
        }
    }

    public static Result run(String str, long j2) {
        return exec(str, null, j2);
    }

    public static Result runWithInput(String str, byte[] bArr, long j2) {
        return exec(str, bArr, j2);
    }

    private static Result exec(String str, final byte[] bArr, long j2) {
        String string;
        Process process = null;
        Thread thread = null;
        try {
            final Process processStart = new ProcessBuilder("/system/bin/su", "-c", str).redirectErrorStream(true).start();
            try {
                final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Thread thread2 = new Thread(new Runnable() { // from class: com.goingpara.app.RootShell.1
                    /* JADX WARN: Code restructure failed: missing block: B:23:?, code lost:
                    
                        return;
                     */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public void run() {
                        /*
                            r6 = this;
                            java.lang.Process r0 = r1     // Catch: java.lang.Throwable -> L2e
                            java.io.InputStream r0 = r0.getInputStream()     // Catch: java.lang.Throwable -> L2e
                            r1 = 4096(0x1000, float:5.74E-42)
                            byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> L2e
                        La:
                            int r2 = r0.read(r1)     // Catch: java.lang.Throwable -> L2e
                            if (r2 > 0) goto L11
                            goto L2e
                        L11:
                            java.io.ByteArrayOutputStream r3 = r2     // Catch: java.lang.Throwable -> L2e
                            monitor-enter(r3)     // Catch: java.lang.Throwable -> L2e
                            java.io.ByteArrayOutputStream r4 = r2     // Catch: java.lang.Throwable -> L2b
                            int r4 = r4.size()     // Catch: java.lang.Throwable -> L2b
                            r5 = 524288(0x80000, float:7.34684E-40)
                            int r5 = r5 - r4
                            if (r5 <= 0) goto L29
                            java.io.ByteArrayOutputStream r4 = r2     // Catch: java.lang.Throwable -> L2b
                            int r2 = java.lang.Math.min(r2, r5)     // Catch: java.lang.Throwable -> L2b
                            r5 = 0
                            r4.write(r1, r5, r2)     // Catch: java.lang.Throwable -> L2b
                        L29:
                            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2b
                            goto La
                        L2b:
                            r6 = move-exception
                            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2b
                            throw r6     // Catch: java.lang.Throwable -> L2e
                        L2e:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.goingpara.app.RootShell.AnonymousClass1.run():void");
                    }
                }, "gp-shell-read");
                thread2.setDaemon(true);
                thread2.start();
                if (bArr != null) {
                    thread = new Thread(new Runnable() { // from class: com.goingpara.app.RootShell.2
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                try {
                                    OutputStream outputStream = processStart.getOutputStream();
                                    outputStream.write(bArr);
                                    outputStream.flush();
                                    outputStream.close();
                                } catch (Throwable unused) {
                                }
                            } catch (Throwable unused2) {
                                processStart.getOutputStream().close();
                            }
                        }
                    }, "gp-shell-write");
                    thread.setDaemon(true);
                    thread.start();
                }
                boolean zWaitFor = processStart.waitFor(j2, TimeUnit.MILLISECONDS);
                if (!zWaitFor) {
                    processStart.destroyForcibly();
                }
                if (thread != null) {
                    try {
                        thread.join(800L);
                    } catch (InterruptedException unused) {
                    }
                }
                try {
                    thread2.join(800L);
                } catch (InterruptedException unused2) {
                }
                synchronized (byteArrayOutputStream) {
                    string = byteArrayOutputStream.toString();
                }
                return new Result(zWaitFor ? processStart.exitValue() : -1, string, true ^ zWaitFor);
            } catch (Throwable th) {
                th = th;
                process = processStart;
                if (process != null) {
                    try {
                        process.destroyForcibly();
                    } catch (Throwable unused3) {
                    }
                }
                return new Result(-1, "shell error: " + th, false);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
