/*
 * Copyright 2026 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package uk.gov.hmrc.hmrcemailrenderer.templates.carf

import uk.gov.hmrc.hmrcemailrenderer.domain.{ MessagePriority, MessageTemplate }
import uk.gov.hmrc.hmrcemailrenderer.templates.FromAddress.govUkTeamAddress
import uk.gov.hmrc.hmrcemailrenderer.templates.ServiceIdentifier.CARF

object CARFTemplates {

  private val getRcaspName: Map[String, String] => String =
    _.getOrElse("rcaspName", "")

  private val rcaspAddedSubject: Map[String, String] => String =
    _.get("rcaspName")
      .map(name => s"$name RCASP added for cryptoasset reporting")
      .getOrElse("RCASP added for cryptoasset reporting")

  private val rcaspUpdatedSubject: Map[String, String] => String =
    _.get("rcaspName")
      .map(name => s"$name details updated for cryptoasset reporting")
      .getOrElse("Details updated for cryptoasset reporting")

  private val rcaspRemovedSubject: Map[String, String] => String =
    _.get("rcaspName")
      .map(name => s"$name RCASP removed from cryptoasset reporting")
      .getOrElse("RCASP removed from cryptoasset reporting")

  val templates: Seq[MessageTemplate] = Seq(
    MessageTemplate.create(
      templateId = "carf_registration_successful",
      fromAddress = govUkTeamAddress,
      service = CARF,
      subject = "Successful registration for cryptoasset reporting",
      plainTemplate = txt.carfRegistrationSuccessful.f,
      htmlTemplate = html.carfRegistrationSuccessful.f,
      priority = Some(MessagePriority.Urgent)
    ),
    MessageTemplate.create(
      templateId = "carf_file_passed_user",
      fromAddress = govUkTeamAddress,
      service = CARF,
      subject = "File successfully sent for cryptoasset reporting",
      plainTemplate = txt.carfFilePassedUser.f,
      htmlTemplate = html.carfFilePassedUser.f,
      priority = Some(MessagePriority.Urgent)
    ),
    MessageTemplate.create(
      templateId = "carf_file_passed_rcasp",
      fromAddress = govUkTeamAddress,
      service = CARF,
      subject = "File successfully sent for cryptoasset reporting",
      plainTemplate = txt.carfFilePassedRcasp.f,
      htmlTemplate = html.carfFilePassedRcasp.f,
      priority = Some(MessagePriority.Urgent)
    ),
    MessageTemplate.create(
      templateId = "carf_file_failed_user",
      fromAddress = govUkTeamAddress,
      service = CARF,
      subject = "File failed checks for cryptoasset reporting",
      plainTemplate = txt.carfFileFailedUser.f,
      htmlTemplate = html.carfFileFailedUser.f,
      priority = Some(MessagePriority.Urgent)
    ),
    MessageTemplate.createWithDynamicSubject(
      templateId = "carf_rcasp_added",
      fromAddress = govUkTeamAddress,
      service = CARF,
      subject = rcaspAddedSubject,
      plainTemplate = txt.carfRcaspAdded.f,
      htmlTemplate = html.carfRcaspAdded.f,
      priority = Some(MessagePriority.Urgent)
    ),
    MessageTemplate.createWithDynamicSubject(
      templateId = "carf_rcasp_updated",
      fromAddress = govUkTeamAddress,
      service = CARF,
      subject = rcaspUpdatedSubject,
      plainTemplate = txt.carfRcaspUpdated.f,
      htmlTemplate = html.carfRcaspUpdated.f,
      priority = Some(MessagePriority.Urgent)
    ),
    MessageTemplate.createWithDynamicSubject(
      templateId = "carf_rcasp_removed",
      fromAddress = govUkTeamAddress,
      service = CARF,
      subject = rcaspRemovedSubject,
      plainTemplate = txt.carfRcaspRemoved.f,
      htmlTemplate = html.carfRcaspRemoved.f,
      priority = Some(MessagePriority.Urgent)
    ),
    MessageTemplate.create(
      templateId = "carf_contact_details_updated",
      fromAddress = govUkTeamAddress,
      service = CARF,
      subject = "You have updated your cryptoasset reporting details",
      plainTemplate = txt.carfContactDetailsUpdated.f,
      htmlTemplate = html.carfContactDetailsUpdated.f,
      priority = Some(MessagePriority.Urgent)
    )
  )
}
