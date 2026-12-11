<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0"
    xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
    xmlns:util="xalan://com.mahesh.cf.encryption.util.BcryptPasswordUtil"
    exclude-result-prefixes="util">
    <xsl:output method="xml" indent="yes"/>
    <xsl:template match="/">
        <Response>
            <Status>PASSWORD ENCRYPTED</Status>
            <xsl:copy-of select="/Request/Email"/>
            <xsl:copy-of select="/Request/LoginPassword"/>
             <EncryptedLoginPassword><xsl:value-of select="util:encrypt(/Request/LoginPassword)"/></EncryptedLoginPassword>
        </Response>
    </xsl:template>
</xsl:stylesheet>