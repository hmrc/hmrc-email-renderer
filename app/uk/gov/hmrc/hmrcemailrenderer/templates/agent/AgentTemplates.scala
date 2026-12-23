/*
 * Copyright 2023 HM Revenue & Customs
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

package uk.gov.hmrc.hmrcemailrenderer.templates.agent

import uk.gov.hmrc.hmrcemailrenderer.domain.{ MessagePriority, MessageTemplate }
import uk.gov.hmrc.hmrcemailrenderer.templates.FromAddress
import uk.gov.hmrc.hmrcemailrenderer.templates.ServiceIdentifier.Agent

object AgentTemplates {

  val templates = Seq(
    MessageTemplate.create(
      templateId = "overseas_application_rejected",
      fromAddress = FromAddress.noReply("HMRC Agent Services"),
      service = Agent,
      subject = "HMRC rejected your agent services account application",
      plainTemplate = txt.overseas_application_rejected.f,
      htmlTemplate = html.overseas_application_rejected.f,
      priority = Some(MessagePriority.Standard)
    ),
    MessageTemplate.create(
      templateId = "overseas_application_accepted",
      fromAddress = FromAddress.noReply("HMRC Agent Services"),
      service = Agent,
      subject = "HMRC approved your agent services account application",
      plainTemplate = txt.overseas_application_accepted.f,
      htmlTemplate = html.overseas_application_accepted.f,
      priority = Some(MessagePriority.Standard)
    ),
    MessageTemplate.create(
      templateId = "overseas_application_received",
      fromAddress = FromAddress.noReply("HMRC Agent Services"),
      service = Agent,
      subject = "HMRC received your agent services account application",
      plainTemplate = txt.overseas_application_received.f,
      htmlTemplate = html.overseas_application_received.f,
      priority = Some(MessagePriority.Standard)
    ),
    MessageTemplate.create(
      templateId = "client_rejected_authorisation_request",
      fromAddress = FromAddress.noReply("HMRC Agent Services"),
      service = Agent,
      subject = "HMRC: Client declined your authorisation request",
      plainTemplate = txt.client_rejected_authorisation_request.f,
      htmlTemplate = html.client_rejected_authorisation_request.f,
      priority = Some(MessagePriority.Urgent)
    ),
    MessageTemplate.create(
      templateId = "client_accepted_authorisation_request",
      fromAddress = FromAddress.noReply("HMRC Agent Services"),
      service = Agent,
      subject = "HMRC: Client accepted your authorisation request",
      plainTemplate = txt.client_accepted_authorisation_request.f,
      htmlTemplate = html.client_accepted_authorisation_request.f,
      priority = Some(MessagePriority.Urgent)
    ),
    MessageTemplate.create(
      templateId = "client_expired_authorisation_request",
      fromAddress = FromAddress.noReply("HMRC Agent Services"),
      service = Agent,
      subject = "HMRC: Your authorisation request has expired",
      plainTemplate = txt.client_expired_authorisation_request.f,
      htmlTemplate = html.client_expired_authorisation_request.f,
      priority = Some(MessagePriority.Urgent)
    ),
    MessageTemplate.create(
      templateId = "agent_services_account_created",
      fromAddress = FromAddress.noReply("HMRC Agent Services"),
      service = Agent,
      subject = "HMRC: agent services account created",
      plainTemplate = txt.agent_services_account_created.f,
      htmlTemplate = html.agent_services_account_created.f,
      priority = Some(MessagePriority.Urgent)
    ),
    MessageTemplate.create(
      templateId = "agent_registration_success",
      fromAddress = FromAddress.noReply("HMRC Agent Services"),
      service = Agent,
      subject = "Update to your agent services account application",
      plainTemplate = txt.agent_registration_success.f,
      htmlTemplate = html.agent_registration_success.f,
      priority = Some(MessagePriority.Urgent)
    ),
    MessageTemplate.create(
      templateId = "agent_registration_success_cy",
      fromAddress = FromAddress.noReply("Gwasanaethau Asiant CThEF"),
      service = Agent,
      subject = "Diweddariad i’ch cais am gyfrif gwasanaethau asiant",
      plainTemplate = txt.agent_registration_success_cy.f,
      htmlTemplate = html.agent_registration_success_cy.f,
      priority = Some(MessagePriority.Urgent)
    ),
    MessageTemplate.create(
      templateId = "agent_registration_application_non_fixable_failure",
      fromAddress = FromAddress.noReply("HMRC Agent Services"),
      service = Agent,
      subject = "Update to your agent services account application",
      plainTemplate = txt.agent_registration_application_non_fixable_failure.f,
      htmlTemplate = html.agent_registration_application_non_fixable_failure.f,
      priority = Some(MessagePriority.Urgent)
    ),
    MessageTemplate.create(
      templateId = "agent_registration_application_non_fixable_failure_cy",
      fromAddress = FromAddress.noReply("Gwasanaethau Asiant CThEF"),
      service = Agent,
      subject = "Diweddariad i’ch cais am gyfrif gwasanaethau asiant",
      plainTemplate = txt.agent_registration_application_non_fixable_failure_cy.f,
      htmlTemplate = html.agent_registration_application_non_fixable_failure_cy.f,
      priority = Some(MessagePriority.Urgent)
    ),
    MessageTemplate.create(
      templateId = "agent_registration_individual_non_fixable_failure",
      fromAddress = FromAddress.noReply("HMRC Agent Services"),
      service = Agent,
      subject = "Update to your agent services account application",
      plainTemplate = txt.agent_registration_individual_non_fixable_failure.f,
      htmlTemplate = html.agent_registration_individual_non_fixable_failure.f,
      priority = Some(MessagePriority.Urgent)
    ),
    MessageTemplate.create(
      templateId = "agent_registration_individual_non_fixable_failure_cy",
      fromAddress = FromAddress.noReply("Gwasanaethau Asiant CThEF"),
      service = Agent,
      subject = "Diweddariad i’ch cais am gyfrif gwasanaethau asiant",
      plainTemplate = txt.agent_registration_individual_non_fixable_failure_cy.f,
      htmlTemplate = html.agent_registration_individual_non_fixable_failure_cy.f,
      priority = Some(MessagePriority.Urgent)
    ),
    MessageTemplate.create(
      templateId = "agent_registration_application_submission_confirmation",
      fromAddress = FromAddress.noReply("HMRC Agent Services"),
      service = Agent,
      subject = "Update to your agent services account application",
      plainTemplate = txt.agent_registration_application_submission_confirmation.f,
      htmlTemplate = html.agent_registration_application_submission_confirmation.f,
      priority = Some(MessagePriority.Urgent)
    ),
    MessageTemplate.create(
      templateId = "agent_registration_application_submission_confirmation_cy",
      fromAddress = FromAddress.noReply("Gwasanaethau Asiant CThEF"),
      service = Agent,
      subject = "Diweddariad i’ch cais am gyfrif gwasanaethau asiant",
      plainTemplate = txt.agent_registration_application_submission_confirmation_cy.f,
      htmlTemplate = html.agent_registration_application_submission_confirmation_cy.f,
      priority = Some(MessagePriority.Urgent)
    ),
    MessageTemplate.createWithDynamicSubject(
      templateId = "agent_registration_application_expiry_reminder",
      fromAddress = FromAddress.noReply("HMRC Agent Services"),
      service = Agent,
      subject = params => s"Update: application ${params("applicationRef")} for an agent services account",
      plainTemplate = txt.agent_registration_application_expiry_reminder.f,
      htmlTemplate = html.agent_registration_application_expiry_reminder.f,
      priority = Some(MessagePriority.Urgent)
    ),
    MessageTemplate.create(
      templateId = "agent_registration_application_expiry_reminder_cy",
      fromAddress = FromAddress.noReply("Gwasanaethau Asiant CThEF"),
      service = Agent,
      subject = "Diweddariad i’ch cais am gyfrif gwasanaethau asiant",
      plainTemplate = txt.agent_registration_application_expiry_reminder_cy.f,
      htmlTemplate = html.agent_registration_application_expiry_reminder_cy.f,
      priority = Some(MessagePriority.Urgent)
    ),
    MessageTemplate.createWithDynamicSubject(
      templateId = "agent_registration_application_expired",
      fromAddress = FromAddress.noReply("HMRC Agent Services"),
      service = Agent,
      subject = params => s"Update: application ${params("applicationRef")} for an agent services account",
      plainTemplate = txt.agent_registration_application_expired.f,
      htmlTemplate = html.agent_registration_application_expired.f,
      priority = Some(MessagePriority.Urgent)
    ),
    MessageTemplate.create(
      templateId = "agent_registration_application_expired_cy",
      fromAddress = FromAddress.noReply("Gwasanaethau Asiant CThEF"),
      service = Agent,
      subject = "Diweddariad i’ch cais am gyfrif gwasanaethau asiant",
      plainTemplate = txt.agent_registration_application_expired_cy.f,
      htmlTemplate = html.agent_registration_application_expired_cy.f,
      priority = Some(MessagePriority.Urgent)
    ),
    MessageTemplate.createWithDynamicSubject(
      templateId = "agent_registration_application_deleted",
      fromAddress = FromAddress.noReply("HMRC Agent Services"),
      service = Agent,
      subject = params => s"Update: application ${params("applicationRef")} for an agent services account",
      plainTemplate = txt.agent_registration_application_deleted.f,
      htmlTemplate = html.agent_registration_application_deleted.f,
      priority = Some(MessagePriority.Urgent)
    ),
    MessageTemplate.create(
      templateId = "agent_registration_application_deleted_cy",
      fromAddress = FromAddress.noReply("Gwasanaethau Asiant CThEF"),
      service = Agent,
      subject = "Diweddariad i’ch cais am gyfrif gwasanaethau asiant",
      plainTemplate = txt.agent_registration_application_deleted_cy.f,
      htmlTemplate = html.agent_registration_application_deleted_cy.f,
      priority = Some(MessagePriority.Urgent)
    ),
    MessageTemplate.create(
      templateId = "agent_registration_application_fixable_failure_expiry_reminder",
      fromAddress = FromAddress.noReply("HMRC Agent Services"),
      service = Agent,
      subject = "Update to your agent services account application",
      plainTemplate = txt.agent_registration_application_fixable_failure_expiry_reminder.f,
      htmlTemplate = html.agent_registration_application_fixable_failure_expiry_reminder.f,
      priority = Some(MessagePriority.Urgent)
    ),
    MessageTemplate.create(
      templateId = "agent_registration_application_fixable_failure_expired",
      fromAddress = FromAddress.noReply("HMRC Agent Services"),
      service = Agent,
      subject = "Update to your agent services account application",
      plainTemplate = txt.agent_registration_application_fixable_failure_expired.f,
      htmlTemplate = html.agent_registration_application_fixable_failure_expired.f,
      priority = Some(MessagePriority.Urgent)
    ),
    MessageTemplate.createWithDynamicSubject(
      templateId = "agent_services_subscription_complete",
      fromAddress = FromAddress.noReply("HMRC Agent Services"),
      service = Agent,
      subject = params => s"HMRC: Your ${params("serviceName")} agent code is ready",
      plainTemplate = txt.agent_services_subscription_complete.f,
      htmlTemplate = html.agent_services_subscription_complete.f,
      priority = Some(MessagePriority.Urgent)
    ),
    MessageTemplate.createWithDynamicSubject(
      templateId = "agent_services_subscription_complete_cy",
      fromAddress = FromAddress.noReply("HMRC Agent Services"),
      service = Agent,
      subject = params => s"CThEF: Mae eich cod asiant ar gyfer ${params("serviceName")} yn barod",
      plainTemplate = txt.agent_services_subscription_complete_cy.f,
      htmlTemplate = html.agent_services_subscription_complete_cy.f,
      priority = Some(MessagePriority.Urgent)
    ),
    MessageTemplate.createWithDynamicSubject(
      templateId = "agent_services_subscription_fail",
      fromAddress = FromAddress.noReply("HMRC Agent Services"),
      service = Agent,
      subject = params => s"HMRC: We could not generate your ${params("serviceName")} agent code",
      plainTemplate = txt.agent_services_subscription_fail.f,
      htmlTemplate = html.agent_services_subscription_fail.f,
      priority = Some(MessagePriority.Urgent)
    ),
    MessageTemplate.createWithDynamicSubject(
      templateId = "agent_services_subscription_fail_cy",
      fromAddress = FromAddress.noReply("Gwasanaethau Asiant CThEF"),
      service = Agent,
      subject = params => s"CThEF: Nid oedd modd i ni greu y cod asiant ar gyfer ${params("serviceName")} i chi",
      plainTemplate = txt.agent_services_subscription_fail_cy.f,
      htmlTemplate = html.agent_services_subscription_fail_cy.f,
      priority = Some(MessagePriority.Urgent)
    ),
    MessageTemplate.create(
      templateId = "agent_services_account_created_cy",
      fromAddress = FromAddress.noReply("Gwasanaethau Asiant CThEF"),
      service = Agent,
      subject = "Cyfrif gwasanaethau asiant CThEF wedi’i greu",
      plainTemplate = txt.agent_services_account_created_cy.f,
      htmlTemplate = html.agent_services_account_created_cy.f,
      priority = Some(MessagePriority.Urgent)
    ),
    MessageTemplate.create(
      templateId = "agent_invitation_about_to_expire_single",
      fromAddress = FromAddress.noReply("HMRC Agent Services"),
      service = Agent,
      subject = "Reminder: authorisation request will expire in 5 days",
      plainTemplate = txt.agent_invitation_about_to_expire_single.f,
      htmlTemplate = html.agent_invitation_about_to_expire_single.f,
      priority = Some(MessagePriority.Standard)
    ),
    MessageTemplate.create(
      templateId = "agent_invitations_about_to_expire",
      fromAddress = FromAddress.noReply("HMRC Agent Services"),
      service = Agent,
      subject = "Reminder: authorisation requests will expire in 5 days",
      plainTemplate = txt.agent_invitations_about_to_expire.f,
      htmlTemplate = html.agent_invitations_about_to_expire.f,
      priority = Some(MessagePriority.Standard)
    ),
    MessageTemplate.create(
      templateId = "agent_permissions_success",
      fromAddress = FromAddress.noReply("HMRC Agent Services"),
      service = Agent,
      subject = "HMRC: access groups in your agent services account",
      plainTemplate = txt.agent_permissions_success.f,
      htmlTemplate = html.agent_permissions_success.f,
      priority = Some(MessagePriority.Standard)
    ),
    MessageTemplate.create(
      templateId = "agent_permissions_success_cy",
      fromAddress = FromAddress.noReply("HMRC Agent Services"),
      service = Agent,
      subject = "CThEF: grwpiau mynediad yn eich cyfrif gwasanaethau asiant",
      plainTemplate = txt.agent_permissions_success_cy.f,
      htmlTemplate = html.agent_permissions_success_cy.f,
      priority = Some(MessagePriority.Standard)
    ),
    MessageTemplate.create(
      templateId = "agent_permissions_some_failed",
      fromAddress = FromAddress.noReply("HMRC Agent Services"),
      service = Agent,
      subject = "HMRC: access groups in your agent services account",
      plainTemplate = txt.agent_permissions_some_failed.f,
      htmlTemplate = html.agent_permissions_some_failed.f,
      priority = Some(MessagePriority.Standard)
    ),
    MessageTemplate.create(
      templateId = "agent_permissions_some_failed_cy",
      fromAddress = FromAddress.noReply("HMRC Agent Services"),
      service = Agent,
      subject = "CThEF: grwpiau mynediad yn eich cyfrif gwasanaethau asiant",
      plainTemplate = txt.agent_permissions_some_failed_cy.f,
      htmlTemplate = html.agent_permissions_some_failed_cy.f,
      priority = Some(MessagePriority.Standard)
    ),
    MessageTemplate.create(
      templateId = "agent_permissions_all_failed",
      fromAddress = FromAddress.noReply("HMRC Agent Services"),
      service = Agent,
      subject = "HMRC: access groups in your agent services account",
      plainTemplate = txt.agent_permissions_all_failed.f,
      htmlTemplate = html.agent_permissions_all_failed.f,
      priority = Some(MessagePriority.Standard)
    ),
    MessageTemplate.create(
      templateId = "agent_permissions_all_failed_cy",
      fromAddress = FromAddress.noReply("HMRC Agent Services"),
      service = Agent,
      subject = "CThEF: grwpiau mynediad yn eich cyfrif gwasanaethau asiant",
      plainTemplate = txt.agent_permissions_all_failed_cy.f,
      htmlTemplate = html.agent_permissions_all_failed_cy.f,
      priority = Some(MessagePriority.Standard)
    ),
    MessageTemplate.create(
      templateId = "agent_permissions_beta_participant_details",
      fromAddress = FromAddress.noReply("HMRC Agent Services"),
      service = Agent,
      subject = "HMRC: access groups in your agent services account",
      plainTemplate = txt.agent_permissions_beta_participant_details.f,
      htmlTemplate = html.agent_permissions_beta_participant_details.f,
      priority = Some(MessagePriority.Standard)
    ),
    MessageTemplate.create(
      templateId = "suspended_contact_details",
      fromAddress = FromAddress.noReply("HMRC Agent Services"),
      service = Agent,
      subject = "HMRC: Agent contact about account suspension",
      plainTemplate = txt.suspended_contact_details.f,
      htmlTemplate = html.suspended_contact_details.f,
      priority = Some(MessagePriority.Standard)
    ),
    MessageTemplate.create(
      templateId = "entity_check_notification",
      fromAddress = FromAddress.noReply("HMRC Agent Services"),
      service = Agent,
      subject = "HMRC: Agent entity check failure report",
      plainTemplate = txt.entity_check_notification.f,
      htmlTemplate = html.entity_check_notification.f,
      priority = Some(MessagePriority.Standard)
    )
  )
}
