<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0"
    xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
    xmlns:util="xalan://com.mahesh.camel.ftp.util.XslTransformUtil"
    exclude-result-prefixes="util">
    <xsl:param name="algorithm"/>
    <xsl:output method="xml" indent="yes"/>
    <xsl:template match="/">    
        <Response>
            <Status>PASSWORD ENCRYPTED</Status>
            <xsl:copy-of select="/Request/Email"/>
            <xsl:copy-of select="/Request/LoginPassword"/>
            <xsl:variable name="passwordStr" select="/Request/LoginPassword"/>  
            <Algorithm><xsl:value-of select="translate($algorithm,'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')"/></Algorithm>          
            <EncryptedLoginPassword><xsl:value-of select="util:encryptPassword($passwordStr,$encryptionMethod)"/></EncryptedLoginPassword>
        </Response>
    </xsl:template>
</xsl:stylesheet>