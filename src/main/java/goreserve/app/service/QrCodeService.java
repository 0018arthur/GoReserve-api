package goreserve.app.service;

public interface QrCodeService {
    byte[] generateQrCode(String data, int width, int height);
}
