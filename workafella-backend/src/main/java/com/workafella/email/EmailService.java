package com.workafella.email;

import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    public void sendVisitorPass(
            String toEmail,
            String visitorName,
            String passId,
            String visitDate,
            String hostName,
            String purpose
    ) {

        try {

            MimeMessage message =
                    mailSender.createMimeMessage();

            MimeMessageHelper helper =
                    new MimeMessageHelper(
                            message,
                            true,
                            "UTF-8"
                    );

            helper.setTo(toEmail);

            helper.setSubject(
                    "Workafella Visitor Pass"
            );

            String html = """
                    <html>
                    <body style="
                        background:#f4f4f4;
                        padding:30px;
                        font-family:Arial,sans-serif;
                    ">

                    <div style="
                        max-width:450px;
                        margin:auto;
                        background:#1E1E1F;
                        border-radius:16px;
                        overflow:hidden;
                        border:2px solid #FAC50F;
                        color:white;
                    ">

                        <div style="
                            background:#FAC50F;
                            padding:20px;
                            text-align:center;
                            color:#1E1E1F;
                        ">
                            <h1 style="
                                margin:0;
                                font-size:24px;
                            ">
                                WORKAFELLA
                            </h1>

                            <p style="
                                margin:5px 0 0 0;
                                font-size:12px;
                                letter-spacing:2px;
                            ">
                                VISITOR PASS
                            </p>
                        </div>

                        <div style="
                            padding:25px;
                        ">

                            <div style="
                                text-align:center;
                                margin-bottom:20px;
                            ">
                                <img
                                src="https://api.qrserver.com/v1/create-qr-code/?size=180x180&data=%s"
                                width="180"
                                height="180"
                                />
                            </div>

                            <div style="
                                text-align:center;
                                color:#FAC50F;
                                font-weight:bold;
                                font-size:18px;
                                margin-bottom:20px;
                            ">
                                %s
                            </div>

                            <hr style="
                                border:0;
                                border-top:1px dashed #555;
                            ">

                            <table style="
                                width:100%%;
                                margin-top:15px;
                                color:white;
                                font-size:14px;
                            ">

                                <tr>
                                    <td>Visitor</td>
                                    <td><b>%s</b></td>
                                </tr>

                                <tr>
                                    <td>Host</td>
                                    <td><b>%s</b></td>
                                </tr>

                                <tr>
                                    <td>Purpose</td>
                                    <td><b>%s</b></td>
                                </tr>

                                <tr>
                                    <td>Date</td>
                                    <td><b>%s</b></td>
                                </tr>

                                <tr>
                                    <td>Status</td>
                                    <td>
                                        <span style="
                                            background:#166534;
                                            padding:4px 10px;
                                            border-radius:4px;
                                            color:white;
                                        ">
                                            ACTIVE
                                        </span>
                                    </td>
                                </tr>

                                <tr>
                                    <td>Permitted</td>
                                    <td>
                                        <b>09:00 AM - 05:00 PM</b>
                                    </td>
                                </tr>

                            </table>

                        </div>

                    </div>

                    <p style="
                        text-align:center;
                        margin-top:20px;
                        color:#555;
                    ">
                        Please present this pass at reception.
                    </p>

                    </body>
                    </html>
                    """.formatted(
                    passId,
                    passId,
                    visitorName,
                    hostName,
                    purpose,
                    visitDate
            );

            helper.setText(
                    html,
                    true
            );

            mailSender.send(message);

        } catch (Exception e) {

            throw new RuntimeException(
                    "Failed to send email",
                    e
            );
        }
    }
}